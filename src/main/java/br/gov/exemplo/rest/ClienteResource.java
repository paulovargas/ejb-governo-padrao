
package br.gov.exemplo.rest;

import br.gov.exemplo.entity.Cliente;
import br.gov.exemplo.facade.ClienteFacade;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/clientes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ClienteResource {

  @Inject
  private ClienteFacade facade;

  @POST
  public void salvar(Cliente c) {
    facade.salvar(c);
  }

  @GET
  public List<Cliente> listar() {
    return facade.listar();
  }
}
