package com.udb.loanservice.service.impl;

import com.udb.loanservice.data.models.Client;
import com.udb.loanservice.data.repositories.ClientRepository;
import com.udb.loanservice.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {

  private final ClientRepository clientRepository;

  public ClientServiceImpl(ClientRepository clientRepository) {
    this.clientRepository = clientRepository;
  }

  @Override
  public Client saveIfNew(Client client) {
    if (client != null && client.getId() == null) {
      return clientRepository.save(client);
    }
    return client;
  }

  @Override
  public Optional<Client> findById(Long id) {
    return clientRepository.findById(id);
  }
}
