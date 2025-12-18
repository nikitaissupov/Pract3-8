package org.example.test1.repository;

import org.example.test1.entity.Roles;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import javax.management.relation.Role;
import java.util.List;
import java.util.Optional;

@RepositoryRestResource
public interface RoleRepository extends CrudRepository<Roles, Long> {
    Optional<Roles> findRolesByName(String name);
}
