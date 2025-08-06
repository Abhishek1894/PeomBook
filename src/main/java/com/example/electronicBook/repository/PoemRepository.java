package com.example.electronicBook.repository;

import com.example.electronicBook.model.Poem;
import com.example.electronicBook.model.Poet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoemRepository extends JpaRepository<Poem, Long>
{
}
