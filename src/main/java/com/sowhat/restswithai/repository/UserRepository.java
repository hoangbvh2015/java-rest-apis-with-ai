package com.sowhat.restswithai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sowhat.restswithai.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    default User update(User user) {
        return save(user);
    }
}
