package org.retailx.client.resource;

import com.retailx.api.ClientApi;
import com.retailx.model.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.retailx.client.service.ClientService;

import java.util.List;

@Path("/api/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class ClientApiImpl implements ClientApi {

    @Inject
    ClientService clientService;

    @Override
    @GET
    public List<Client> apiClientsGet() {
        return clientService.getAllClients();
    }

    @Override
    @Transactional
    @POST
    public Client apiClientsPost(Client client) {
        Client created = clientService.createClient(client);
        return created;
    }

    @Override
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.WILDCARD)
    public Client apiClientsIdGet(@PathParam("id") Integer id) {
        Client client = clientService.getClientById(id);
        if (client == null) {
            throw new jakarta.ws.rs.NotFoundException("Cliente con ID " + id + " no encontrado");
        }
        return client;
    }

    @Override
    @Transactional
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Client apiClientsIdPut(@PathParam("id") Integer id, Client client) {
        Client updated = clientService.updateClient(id, client);
        if (updated == null) {
            throw new jakarta.ws.rs.NotFoundException("Cliente con ID " + id + " no encontrado");
        }
        return updated;
    }

    @Transactional
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.WILDCARD)
    public void apiClientsIdDelete(@PathParam("id") Integer id) {
        boolean deleted = clientService.deleteClient(id);
        if (!deleted) {
            throw new jakarta.ws.rs.NotFoundException("Cliente con ID " + id + " no encontrado");
        }
    }

}
