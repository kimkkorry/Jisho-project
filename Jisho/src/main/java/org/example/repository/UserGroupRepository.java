package org.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.example.domain.UserGroup;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long>{
}
