package com.userprofileManagement1.user_profilemanagement1.mapper;

import com.userprofileManagement1.user_profilemanagement1.Dto.ProfileDTO;
import com.userprofileManagement1.user_profilemanagement1.Entity.ProfileEntity;
import com.userprofileManagement1.user_profilemanagement1.Entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class ProfileMapper {
    public ProfileDTO toDto(ProfileEntity entity){
        ProfileDTO dto=new ProfileDTO();
        dto.setProfile_id(entity.getProfile_id());
        dto.setFull_name(entity.getFull_name());
        dto.setDob(entity.getDob());
        dto.setPhone_number(entity.getPhone_number());
        dto.setAddress(entity.getAddress());
        dto.setUser_id(entity.getUser().getUser_id());
        return dto;
    }
    public ProfileEntity toEntity(ProfileDTO dto){
        ProfileEntity entity=new ProfileEntity();
        entity.setProfile_id(dto.getProfile_id());
        entity.setFull_name(dto.getFull_name());
        entity.setDob(dto.getDob());
        entity.setPhone_number(dto.getPhone_number());
        entity.setAddress(dto.getAddress());
        UserEntity users=new UserEntity();
        users.setUser_id(dto.getUser_id());
        entity.setUser(users);
        return entity;
    }
}
