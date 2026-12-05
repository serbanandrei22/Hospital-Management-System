package com.example.hospital.repository.jpa;

import com.example.hospital.model.HasId;
import com.example.hospital.repository.BaseRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public abstract class JpaBaseRepository<T extends HasId> implements BaseRepository<T> {
    protected final JpaRepository<T, String> jpaRepository;

    protected JpaBaseRepository(JpaRepository<T, String> jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(T object) {
        if (object.getId() == null || object.getId().trim().isEmpty()) {
            int maxId = 0;
            for (T existing : jpaRepository.findAll()) {
                try {
                    int num = Integer.parseInt(existing.getId());
                    if (num > maxId) maxId = num;
                } catch (NumberFormatException ignored) {
                }
            }
            object.setId(String.valueOf(maxId + 1));
        }
        jpaRepository.save(object);
    }

    @Override
    public List<T> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public T findById(String id) {
        if (id == null) return null;
        return jpaRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(String id) {
        if (id != null && jpaRepository.existsById(id)) {
            jpaRepository.deleteById(id);
        }
    }
}