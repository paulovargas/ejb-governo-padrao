
package br.gov.exemplo.facade;

import br.gov.exemplo.entity.Cliente;
import br.gov.exemplo.service.ClienteService;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
public class ClienteFacade {

  @Inject
  private ClienteService service;

  public void salvar(Cliente c) {
    service.cadastrar(c);
  }

  public List<Cliente> listar() {
    return service.listar();
  }
}
