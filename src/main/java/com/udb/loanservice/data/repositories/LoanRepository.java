package com.udb.loanservice.data.repositories;

import com.udb.loanservice.data.models.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {}
