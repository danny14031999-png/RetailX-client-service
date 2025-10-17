package org.retailx.client.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.retailx.client.entity.ClientEntity;

@ApplicationScoped
public class ClientRepository implements PanacheRepository<ClientEntity> {

}
