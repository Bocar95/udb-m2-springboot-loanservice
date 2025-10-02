package com.udb.loanservice.service;

import com.udb.loanservice.data.models.Client;

import java.util.Optional;

public interface ClientService {

  Client saveIfNew(Client client);

  Optional<Client> findById(Long id);

}
