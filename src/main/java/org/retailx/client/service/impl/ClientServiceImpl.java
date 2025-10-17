package org.retailx.client.service.impl;

import com.retailx.model.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.retailx.client.entity.ClientEntity;
import org.retailx.client.mapper.EntityModelMapper;
import org.retailx.client.repository.ClientRepository;
import org.retailx.client.service.ClientService;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ClientServiceImpl implements ClientService {

    @Inject
    ClientRepository repository;

    @Override
    public List<Client> getAllClients() {
        return repository.listAll().stream()
                .map(EntityModelMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Client createClient(Client clientModel) {
        ClientEntity entity = EntityModelMapper.toEntity(clientModel);
        repository.persist(entity);
        repository.flush();
        return EntityModelMapper.toModel(entity);
    }

    @Override
    public Client getClientById(Integer id) {
        if (id == null) return null;
        ClientEntity entity = repository.findByIdOptional(id.longValue())
                .orElse(null); // evita NullPointerException
        return EntityModelMapper.toModel(entity);
    }

    @Override
    @Transactional
    public Client updateClient(Integer id, Client clientModel) {
        if (id == null) return null;
        ClientEntity existing = repository.findByIdOptional(id.longValue()).orElse(null);
        if (existing == null) {
            return null;
        }
        EntityModelMapper.updateEntityFromModel(clientModel, existing);
        repository.flush(); // fuerza sincronización antes del commit
        return EntityModelMapper.toModel(existing);
    }

    @Override
    @Transactional
    public boolean deleteClient(Integer id) {
        if (id == null) return false;
        return repository.deleteById(id.longValue());
    }
}
