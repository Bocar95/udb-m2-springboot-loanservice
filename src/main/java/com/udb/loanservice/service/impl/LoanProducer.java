package com.udb.loanservice.service.impl;

import com.udb.communs.kafka.LoanCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class LoanProducer {

  private final KafkaTemplate<String, LoanCreatedEvent> kafkaTemplate;

  public LoanProducer(KafkaTemplate<String, LoanCreatedEvent> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void sendLoanCreatedEvent(LoanCreatedEvent event) {
    kafkaTemplate.send("loan-created", event);
  }
}
