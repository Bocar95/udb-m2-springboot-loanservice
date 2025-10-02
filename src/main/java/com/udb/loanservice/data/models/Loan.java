package com.udb.loanservice.data.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.udb.loanservice.data.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Double montant;

  private Integer duree; // en mois

  private Double taux;

  @Enumerated(EnumType.STRING)
  private LoanStatus statut;

  @ManyToOne
  @JoinColumn(name = "client_id", referencedColumnName = "id")
  @JsonBackReference("client-loan")
  private Client client;

}
