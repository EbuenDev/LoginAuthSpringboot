package com.devian.LoginAuthMysql.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devian.LoginAuthMysql.model.UserEntity;


public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);
}
