package com.userprofileManagement1.user_profilemanagement1.mapper;

import com.userprofileManagement1.user_profilemanagement1.Dto.UserDTO;
import com.userprofileManagement1.user_profilemanagement1.Entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDTO toDto(UserEntity entity){
        UserDTO dto=new UserDTO();
        dto.setUser_id(entity.getUser_id());
        dto.setUsername(entity.getUsername());
        dto.setUser_email(entity.getPassword());
        return dto;

    }
    public UserEntity toEntity(UserDTO dto){
        UserEntity entity=new UserEntity();
        entity.setUser_id(dto.getUser_id());
        entity.setUsername(dto.getUsername());
        entity.setUser_email(dto.getUser_email());
        entity.setPassword(dto.getPassword());
        return entity;
    }
}
