package com.udb.loanservice.data.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nom;

  private String email;

  private String telephone;

  @OneToMany(mappedBy = "client")
  @JsonManagedReference("client-loan")
  private java.util.List<Loan> loanList;

}

