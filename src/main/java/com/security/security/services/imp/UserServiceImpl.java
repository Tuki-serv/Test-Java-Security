package com.security.security.services.imp;

import com.security.security.persistence.entities.UserEntity;
import com.security.security.persistence.repositories.UserRepository;
import com.security.security.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    UserRepository userRepository;


    @Override
    public List<UserEntity> findAllUsers() {
        return userRepository.findAll();
    }
}
