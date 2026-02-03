package com.security.security.services.models.validation;

import com.security.security.persistence.entities.UserEntity;
import com.security.security.services.models.dtos.ResponceDTO;

public class UserValidation {

    public ResponceDTO validate(UserEntity user){
        ResponceDTO responce = new ResponceDTO();

        responce.setNumOfErrors(0);

        if(user.getFirtsName() == null ||
           user.getFirtsName().length() < 3 ||
           user.getFirtsName().length() > 15
        ){
            responce.setNumOfErrors(responce.getNumOfErrors() + 1);
            responce.setMessage("El campo firstName no puede ser nulo," +
                    " tambien tiene que tener entre 3 y 15 caracteres");
        }

        if (user.getLastName() == null ||
            user.getLastName().length() < 3 ||
            user.getLastName().length() >30
        ){
            responce.setNumOfErrors(responce.getNumOfErrors() + 1);
            responce.setMessage("El campo lastName no puede ser nulo," +
                    " tambien tiene que tener entre 3 y 30 caracteres");
        }

        if(user.getEmail() == null ||
           !user.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
        ){
            responce.setNumOfErrors(responce.getNumOfErrors() + 1);
            responce.setMessage("El campo email no es valido");
        }

        if (user.getPassword() == null ||
            !user.getPassword().matches("^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[a-zA]).{8,16}$")
        ){
            responce.setNumOfErrors(responce.getNumOfErrors() + 1);
            responce.setMessage("La contraseña debe tener entre 8 y 16 caracteres, al menos un número, una minúscula y una mayúscula");
        }

        return responce;
    }
}
