package com.security.security.services;

import com.security.security.persistence.entities.UserEntity;
import com.security.security.services.models.dtos.LoginDTO;
import com.security.security.services.models.dtos.ResponceDTO;

import java.util.HashMap;

public interface IAuthService {

    public HashMap<String, String> login(LoginDTO login) throws Exception;

    public ResponceDTO register(UserEntity user) throws Exception;
}
