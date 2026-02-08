
package br.gov.exemplo.entity;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "cliente")
public class Cliente implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq")
  @SequenceGenerator(name = "cliente_seq", sequenceName = "cliente_seq", allocationSize = 1)
  private Long id;

  @Column(nullable = false, length = 150)
  private String nome;

  @Column(nullable = false, length = 150)
  private String email;

  // getters e setters
}
