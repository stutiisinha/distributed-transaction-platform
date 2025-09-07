package com.example.dtp.ledger.search;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Document(indexName = "transactions")
public class TransactionDoc {
  @Id
  private String id;
  private String accountId;
  private BigDecimal amount;
  private String currency;
  private Instant timestamp;
  private String merchant;
  private String category;

  // getters/setters omitted for brevity
  public String getId(){return id;} public void setId(String id){this.id=id;}
  public String getAccountId(){return accountId;} public void setAccountId(String s){this.accountId=s;}
  public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal a){this.amount=a;}
  public String getCurrency(){return currency;} public void setCurrency(String c){this.currency=c;}
  public Instant getTimestamp(){return timestamp;} public void setTimestamp(Instant t){this.timestamp=t;}
  public String getMerchant(){return merchant;} public void setMerchant(String m){this.merchant=m;}
  public String getCategory(){return category;} public void setCategory(String c){this.category=c;}
}
