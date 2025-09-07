package com.example.dtp.ledger.config;

import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HBaseConfig {

  @Bean
  public org.apache.hadoop.conf.Configuration hbaseConfiguration() {
    org.apache.hadoop.conf.Configuration conf = HBaseConfiguration.create();
    // For docker-compose local dev — adjust to your cluster if needed
    conf.set("hbase.zookeeper.quorum", "localhost");
    conf.set("hbase.zookeeper.property.clientPort", "2181");
    return conf;
  }

  @Bean
  public Connection hbaseConnection(org.apache.hadoop.conf.Configuration conf) throws Exception {
    return ConnectionFactory.createConnection(conf);
  }
}
