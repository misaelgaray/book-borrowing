package com.digitalbooks.digitalbooks.repository;

import com.digitalbooks.digitalbooks.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<AuthorEntity, String> {
    public List<AuthorEntity> findByName(String name);
}
