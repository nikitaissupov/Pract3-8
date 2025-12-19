package org.example.test1.repository;

import org.example.test1.entity.User;
import org.example.test1.repository.criteria_api.MyUserRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Long>, MyUserRepository {

}
