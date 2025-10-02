package com.udb.loanservice.web.kafka;

import com.udb.communs.kafka.InterestCalculatedEvent;
import com.udb.loanservice.data.enums.LoanStatus;
import com.udb.loanservice.data.models.Loan;
import com.udb.loanservice.data.repositories.LoanRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InterestEventConsumer {

  private final LoanRepository loanRepository;

  public InterestEventConsumer(LoanRepository loanRepository) {
    this.loanRepository = loanRepository;
  }

  @KafkaListener(topics = "interest-calculated", groupId = "loan-service-group")
  public void consumeInterestCalculatedEvent(InterestCalculatedEvent event) {
    System.out.println("📥 InterestCalculatedEvent reçu : " + event);

    Optional<Loan> loanOpt = loanRepository.findById(event.getLoanId());
    if (loanOpt.isPresent()) {
      Loan loan = loanOpt.get();
      if (event.getSuccess()) {
        loan.setStatut(LoanStatus.TERMINER);
      } else {
        loan.setStatut(LoanStatus.ECHEC);
      }
      loanRepository.save(loan);
      System.out.println("✅ Statut du prêt mis à jour : " + loan.getStatut());
    } else {
      System.out.println("⚠️ Aucun prêt trouvé pour loanId=" + event.getLoanId());
    }
  }
}
