package com.example.dtp.ledger.search;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface TransactionRepository extends ElasticsearchRepository<TransactionDoc, String> {}
