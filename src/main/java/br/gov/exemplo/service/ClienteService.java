
package br.gov.exemplo.service;

import br.gov.exemplo.dao.ClienteDAO;
import br.gov.exemplo.entity.Cliente;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
public class ClienteService {

  @Inject
  private ClienteDAO dao;

  public void cadastrar(Cliente c) {
    dao.salvar(c);
  }

  public List<Cliente> listar() {
    return dao.listar();
  }
}
