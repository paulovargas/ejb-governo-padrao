
package br.gov.exemplo.dao;

import br.gov.exemplo.entity.Cliente;

import javax.ejb.Stateless;
import javax.persistence.*;
import java.util.List;

@Stateless
public class ClienteDAO {

  @PersistenceContext(unitName = "SistemaPU")
  private EntityManager em;

  public void salvar(Cliente c) {
    em.persist(c);
  }

  public List<Cliente> listar() {
    return em.createQuery("SELECT c FROM Cliente c", Cliente.class)
             .getResultList();
  }
}
