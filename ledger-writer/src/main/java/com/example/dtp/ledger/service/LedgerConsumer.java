package com.example.dtp.ledger.service;

import com.example.dtp.common.dto.TransactionEvent;
import com.example.dtp.ledger.dao.HBaseTransactionDao;
import com.example.dtp.ledger.search.TransactionDoc;
import com.example.dtp.ledger.search.TransactionRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LedgerConsumer {

  private final HBaseTransactionDao dao;
  private final TransactionRepository repo;

  public LedgerConsumer(HBaseTransactionDao dao, TransactionRepository repo) {
    this.dao = dao; this.repo = repo;
  }

  @KafkaListener(topics = "${app.kafka.topic:transactions}")
  @Transactional
  public void onMessage(TransactionEvent ev) throws Exception {
    // 1) HBase upsert (idempotent by row key = txnId)
    dao.upsert(ev);

    // 2) Index to Elasticsearch (document id = txnId ensures idempotency)
    TransactionDoc doc = new TransactionDoc();
    doc.setId(ev.txnId());
    doc.setAccountId(ev.accountId());
    doc.setAmount(ev.amount());
    doc.setCurrency(ev.currency());
    doc.setTimestamp(ev.timestamp());
    doc.setMerchant(ev.merchant());
    doc.setCategory(ev.category());
    repo.save(doc);
  }
}
