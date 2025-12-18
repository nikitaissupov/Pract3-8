package org.example.test1.repository;

import org.example.test1.entity.User;
import org.example.test1.repository.criteria_api.MyUserRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path = "users")
public interface UserRepository extends CrudRepository<User, Long>, MyUserRepository {

}
