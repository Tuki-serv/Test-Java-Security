package com.security.security.services;

import com.security.security.persistence.entities.UserEntity;

import java.util.List;

public interface IUserService {
    public List<UserEntity> findAllUsers();
}
