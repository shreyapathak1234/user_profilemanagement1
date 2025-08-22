package com.userprofileManagement1.user_profilemanagement1.Service;

import com.userprofileManagement1.user_profilemanagement1.Dto.ProfileDTO;
import com.userprofileManagement1.user_profilemanagement1.Entity.ProfileEntity;
import com.userprofileManagement1.user_profilemanagement1.mapper.ProfileMapper;
import com.userprofileManagement1.user_profilemanagement1.Repository.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    public ProfileService(ProfileRepository profileRepository, ProfileMapper profileMapper) {
        this.profileRepository = profileRepository;
        this.profileMapper = profileMapper;
    }


    public ProfileDTO create(ProfileDTO dto) {
        ProfileEntity entity = profileMapper.toEntity(dto);
        ProfileEntity saved = profileRepository.save(entity);
        return profileMapper.toDto(saved);
    }


    public ProfileDTO getById(Long id) {
        ProfileEntity entity = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found with id " + id));
        return profileMapper.toDto(entity);
    }


    public List<ProfileDTO> getAll() {
        return profileRepository.findAll()
                .stream()
                .map(profileMapper::toDto)
                .collect(Collectors.toList());
    }

    public ProfileDTO update(Long id, ProfileDTO dto) {
        ProfileEntity entity = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found with id " + id));


        entity.setPhone_number(dto.getPhone_number());
        entity.setAddress(dto.getAddress());


        ProfileEntity updated = profileRepository.save(entity);
        return profileMapper.toDto(updated);
    }


    public void deleteById(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new RuntimeException("Profile not found with id " + id);
        }
        profileRepository.deleteById(id);
    }
}
