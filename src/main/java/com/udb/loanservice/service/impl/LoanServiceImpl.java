package com.udb.loanservice.service.impl;

import com.udb.communs.kafka.LoanCreatedEvent;
import com.udb.loanservice.data.enums.LoanStatus;
import com.udb.loanservice.data.models.Client;
import com.udb.loanservice.data.models.Loan;
import com.udb.loanservice.data.repositories.ClientRepository;
import com.udb.loanservice.data.repositories.LoanRepository;
import com.udb.loanservice.service.ClientService;
import com.udb.loanservice.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class LoanServiceImpl implements LoanService {

  private final LoanRepository loanRepository;
  private final ClientService clientService;
  private final LoanProducer loanProducer;

  public LoanServiceImpl(LoanRepository loanRepository, ClientService clientService, LoanProducer loanProducer) {
    this.loanRepository = loanRepository;
    this.clientService = clientService;
    this.loanProducer = loanProducer;
  }

  @Override
  public Loan createLoan(Loan loan) {
    loan.setStatut(LoanStatus.EN_ATTENTE);

    Client client = clientService.saveIfNew(loan.getClient());
    loan.setClient(client);

    Loan savedLoan = loanRepository.save(loan);

    // on publie l’événement Kafka
    LoanCreatedEvent event = LoanCreatedEvent.builder()
        .loanId(savedLoan.getId())
        .montant(savedLoan.getMontant())
        .duree(savedLoan.getDuree())
        .taux(savedLoan.getTaux())
        .build();
    loanProducer.sendLoanCreatedEvent(event);

    return savedLoan;
  }

  @Override
  public Loan getLoan(Long id) {
    return loanRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Prêt introuvable"));
  }
}
