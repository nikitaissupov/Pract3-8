package org.example.test1.repository;

import org.example.test1.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private List<User> userList = new ArrayList<>();

    @Override
    public void createUser(User user) {
        userList.add(user);
    }

    @Override
    public User getUserById(Long id) {
        return userList
                .stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> getAllUser() {
        return userList;
    }

    @Override
    public void updateUserById(Long id, User user) {
        User findUser = getUserById(id);
        if (findUser == null) {
            return;
        }
        findUser.setName(user.getName());
        findUser.setEmail(user.getEmail());
        findUser.setPassword(user.getPassword());
    }

    @Override
    public void deleteUserById(Long id) {
        User findUser = getUserById(id);
        if (findUser == null)
            return;
        userList.remove(findUser);
    }
}
