package com.udb.loanservice.service;

import com.udb.loanservice.data.models.Loan;

public interface LoanService {

  Loan createLoan(Loan loan);
  Loan getLoan(Long id);
}
