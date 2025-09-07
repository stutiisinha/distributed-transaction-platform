package com.example.dtp.ingest.web;

import com.example.dtp.common.dto.TransactionEvent;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

  private final KafkaTemplate<String, TransactionEvent> template;
  private final ProducerFactory<String, TransactionEvent> pf;
  private final String topic;

  public TransactionController(
      KafkaTemplate<String, TransactionEvent> template,
      ProducerFactory<String, TransactionEvent> pf,
      @Value("${app.kafka.topic:transactions}") String topic) {
    this.template = template; this.pf = pf; this.topic = topic;
  }

  @PostMapping
  @Transactional
  public ResponseEntity<?> publish(@RequestBody @Valid TransactionEvent event) {
    template.executeInTransaction(t -> {
      t.send(topic, event.txnId(), event);
      return true;
    });
    return ResponseEntity.accepted().build();
  }
}
