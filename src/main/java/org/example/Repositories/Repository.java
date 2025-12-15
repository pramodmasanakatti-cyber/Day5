package org.example.Repositories;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

public interface Repository<ID,T> {
    void save(ID id,T entity);
    Optional<T> findById(ID id);
    Collection<T> findAll();
}
