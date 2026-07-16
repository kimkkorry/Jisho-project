package org.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.example.domain.Word;

@Repository
public interface WordRepository extends JpaRepository<Word, Long>{
}
