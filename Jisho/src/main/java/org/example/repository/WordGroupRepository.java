package org.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.example.domain.WordGroup;

@Repository
public interface WordGroupRepository extends JpaRepository<WordGroup, Long>{
}
