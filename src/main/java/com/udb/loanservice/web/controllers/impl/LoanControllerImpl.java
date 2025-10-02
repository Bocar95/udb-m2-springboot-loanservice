package com.udb.loanservice.web.controllers.impl;

import com.udb.loanservice.data.models.Loan;
import com.udb.loanservice.service.LoanService;
import com.udb.loanservice.web.controllers.LoanController;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/loans")
public class LoanControllerImpl implements LoanController {

  private final LoanService loanService;

  public LoanControllerImpl(LoanService loanService){
    this.loanService = loanService;
  };

  @Override
  public Loan createLoan(Loan loan) {
    return loanService.createLoan(loan);
  }

  @Override
  public Loan getLoan(Long id) {
    return loanService.getLoan(id);
  }

}
