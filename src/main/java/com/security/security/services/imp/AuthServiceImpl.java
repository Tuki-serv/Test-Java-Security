package com.security.security.services.imp;

import com.security.security.persistence.entities.UserEntity;
import com.security.security.persistence.repositories.UserRepository;
import com.security.security.services.IAuthService;
import com.security.security.services.IJWTUtilityService;
import com.security.security.services.models.dtos.LoginDTO;
import com.security.security.services.models.dtos.ResponceDTO;
import com.security.security.services.models.validation.UserValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class AuthServiceImpl implements IAuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private IJWTUtilityService jwtUtilityService;

    @Autowired
    private UserValidation userValidation;

    @Override
    public HashMap<String, String> login(LoginDTO login) throws Exception {
        try{
            HashMap<String, String> jwt = new HashMap<>();

            Optional<UserEntity> user = userRepository.findByEmail(login.getEmail());

            if (user.isEmpty()){
                jwt.put("error","User not registered!");
                return jwt;
            }

            if (verifyPassword(login.getPassword(), user.get().getPassword())){
                jwt.put("jwt",jwtUtilityService.generateJWT(user.get().getId()));
            }else {
                jwt.put("error","Authentication failed");
            }

            return jwt;

        }catch (Exception e){
            throw new Exception(e.toString());
        }
    }

    public ResponceDTO register(UserEntity user) throws Exception{
        try{
            ResponceDTO responce = userValidation.validate(user);

            if (responce.getNumOfErrors() > 0){
                return responce;
            }

            List<UserEntity> getAllUsers = userRepository.findAll();

            for(UserEntity repeatFields : getAllUsers){
                if (repeatFields != null){
                    responce.setNumOfErrors(1);
                    responce.setMessage("User already exists!");
                }
            }

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
            user.setPassword(encoder.encode(user.getPassword()));
            userRepository.save(user);
            responce.setMessage("User created succefully!");

            return responce;

        }catch (Exception e){
            throw new Exception(e.toString());
        }
    }

    private boolean verifyPassword(String enteredPassword, String storePassword){
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.matches(enteredPassword, storePassword);
    }
}
