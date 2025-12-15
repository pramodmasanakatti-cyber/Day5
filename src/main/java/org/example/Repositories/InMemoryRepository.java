package org.example.Repositories;

import java.util.*;

public class InMemoryRepository<ID,T> implements Repository<ID,T>{
    public final Map<ID,T> storage=new HashMap<>();

    @Override
    public void save(ID id, T entity) {
        storage.put(id,entity);
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Collection<T> findAll() {
        return storage.values();
    }
}
