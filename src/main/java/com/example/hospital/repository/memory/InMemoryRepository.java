package com.example.hospital.repository.memory;

import com.example.hospital.model.HasId;
import com.example.hospital.repository.BaseRepository;

import java.util.ArrayList;
import java.util.List;

public abstract class InMemoryRepository<T extends HasId> implements BaseRepository<T> {
    protected List<T> objects;

    public InMemoryRepository() {
        this.objects = new ArrayList<>();
    }

    @Override
    public void save(T object) {
        if (object.getId() == null || object.getId().trim().isEmpty()) {
            int maxId = 0;
            for (T existing : objects) {
                try {
                    int num = Integer.parseInt(existing.getId());
                    if (num > maxId) maxId = num;
                } catch (NumberFormatException ignored) {
                }
            }
            object.setId(String.valueOf(maxId + 1));
        }
        delete(object.getId());
        this.objects.add(object);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(this.objects);
    }

    @Override
    public T findById(String id) {
        for (T obj : this.objects) {
            if (obj.getId() != null && obj.getId().equals(id)) {
                return obj;
            }
        }
        return null;
    }

    @Override
    public void delete(String id) {
        this.objects.removeIf(obj -> obj.getId() != null && obj.getId().equals(id));
    }
}