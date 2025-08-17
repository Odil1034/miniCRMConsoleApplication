package uz.pdp.miniCRM.backend.repository;


import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.List;
import java.util.UUID;

public interface BaseRepository<T extends BaseModel> {
    boolean save(T t);

    T update(T t);

    boolean delete(UUID id);

    T get(UUID id);

    List<T> getAll();
}
