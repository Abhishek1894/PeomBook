package com.example.electronicBook.repository;

import com.example.electronicBook.model.Poet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoetRepository extends JpaRepository<Poet, Long>
{
    boolean existsByEmail(String email);
}
