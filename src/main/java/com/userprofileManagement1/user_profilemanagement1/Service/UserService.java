package com.userprofileManagement1.user_profilemanagement1.Service;

import com.userprofileManagement1.user_profilemanagement1.Dto.UserDTO;
import com.userprofileManagement1.user_profilemanagement1.Entity.UserEntity;
import com.userprofileManagement1.user_profilemanagement1.Repository.UserRepository;
import com.userprofileManagement1.user_profilemanagement1.mapper.UserMapper;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }
    public UserDTO create(UserDTO userdto) {
        UserEntity entity = userMapper.toEntity(userdto);
        UserEntity savedEntity = userRepository.save(entity);
        return userMapper.toDto(savedEntity);
    }
    public UserDTO getUserById(Long id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
        return userMapper.toDto(entity);
    }
    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }
    public UserDTO updateUser(Long id, UserDTO dto) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        entity.setUsername(dto.getUsername());
        entity.setUser_email(dto.getUser_email());
        entity.setPassword(dto.getPassword());

        UserEntity updated = userRepository.save(entity);
        return userMapper.toDto(updated);
    }

    public void deleteById(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id " + id);
        }
        userRepository.deleteById(id);
    }
}
