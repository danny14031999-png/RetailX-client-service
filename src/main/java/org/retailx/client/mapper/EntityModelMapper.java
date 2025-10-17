package org.retailx.client.mapper;

import com.retailx.model.Client;
import org.retailx.client.entity.ClientEntity;

public final class EntityModelMapper {

    private EntityModelMapper() {
    }

    public static Client toModel(ClientEntity e) {
        if (e == null) return null;
        Client m = new Client();
        if (e.getId() != null) {
            m.setId(e.getId().intValue());
        }
        m.setName(e.getName());
        m.setEmail(e.getEmail());
        m.setDocument(e.getDocument());
        return m;
    }

    public static ClientEntity toEntity(Client m) {
        if (m == null) return null;
        ClientEntity e = new ClientEntity();
        if (m.getId() != null) {
            e.setId(m.getId().longValue());
        }
        e.setName(m.getName());
        e.setEmail(m.getEmail());
        e.setDocument(m.getDocument());
        return e;
    }

    public static void updateEntityFromModel(Client model, ClientEntity entity) {
        if (model == null || entity == null) return;
        if (model.getName() != null) entity.setName(model.getName());
        if (model.getEmail() != null) entity.setEmail(model.getEmail());
        if (model.getDocument() != null) entity.setDocument(model.getDocument());
    }
}
