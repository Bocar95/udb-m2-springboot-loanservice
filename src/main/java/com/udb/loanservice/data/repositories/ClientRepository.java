package com.udb.loanservice.data.repositories;

import com.udb.loanservice.data.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {}
