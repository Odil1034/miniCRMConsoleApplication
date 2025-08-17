package uz.pdp.miniCRM.backend.service;

import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.List;
import java.util.UUID;

public interface BaseService<T extends BaseModel> {

    boolean create(T t);

    T findById(UUID id);

    T update(T t);

    void delete(T t);

    List<T> getAll();

    default boolean checkStr(String str) {
        return str != null && !str.trim().isEmpty() && str.isBlank();
    }

}
