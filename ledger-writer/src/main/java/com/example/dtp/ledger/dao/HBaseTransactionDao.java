package com.example.dtp.ledger.dao;

import com.example.dtp.common.dto.TransactionEvent;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.*;
import org.apache.hadoop.hbase.util.Bytes;
import org.springframework.stereotype.Repository;

@Repository
public class HBaseTransactionDao {
  private final Connection connection;
  private static final TableName TABLE = TableName.valueOf("transactions");
  private static final byte[] CF = Bytes.toBytes("c");

  public HBaseTransactionDao(Connection connection) { this.connection = connection; }

  public void upsert(TransactionEvent ev) throws Exception {
    try (Table table = connection.getTable(TABLE)) {
      Put put = new Put(Bytes.toBytes(ev.txnId()));
      put.addColumn(CF, Bytes.toBytes("accountId"), Bytes.toBytes(ev.accountId()));
      put.addColumn(CF, Bytes.toBytes("amount"), Bytes.toBytes(ev.amount().toPlainString()));
      put.addColumn(CF, Bytes.toBytes("currency"), Bytes.toBytes(ev.currency()));
      put.addColumn(CF, Bytes.toBytes("timestamp"), Bytes.toBytes(ev.timestamp().toString()));
      if (ev.merchant() != null) put.addColumn(CF, Bytes.toBytes("merchant"), Bytes.toBytes(ev.merchant()));
      if (ev.category() != null) put.addColumn(CF, Bytes.toBytes("category"), Bytes.toBytes(ev.category()));
      table.put(put);
    }
  }
}
