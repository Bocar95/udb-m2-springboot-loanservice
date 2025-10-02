package com.udb.loanservice.web.controllers;

import com.udb.loanservice.data.models.Loan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface LoanController {

  @PostMapping
  Loan createLoan(@RequestBody Loan loan);

  @GetMapping("/{id}")
  Loan getLoan(@PathVariable Long id);

}
