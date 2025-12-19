package org.example.test1.repository;

import org.example.test1.entity.Roles;
import org.springframework.data.repository.CrudRepository;

public interface RoleRepository extends CrudRepository<Roles, Long> {
}
