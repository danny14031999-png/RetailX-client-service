package org.retailx.client.service;

import com.retailx.model.Client;

import java.util.List;

public interface ClientService {
    List<Client> getAllClients();
    Client createClient(Client clientModel);
    Client getClientById(Integer id);
    Client updateClient(Integer id, Client clientModel);
    boolean deleteClient(Integer id);
}