package com.userprofileManagement1.user_profilemanagement1.Controller;

import com.userprofileManagement1.user_profilemanagement1.Dto.ProfileDTO;
import com.userprofileManagement1.user_profilemanagement1.Service.ProfileService;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Repository
@RequestMapping("/Profile")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }
    @PostMapping("/add")
    public ProfileDTO create(@RequestBody ProfileDTO profiledto){
        return profileService.create(profiledto);
    }
    @GetMapping("/{id}")
    public ProfileDTO getAll(@PathVariable Long id){
        return profileService.getById(id);
    }
    @GetMapping
    public List<ProfileDTO> getAll(){
        return profileService.getAll();
    }
    @PutMapping("/{id}")
    public ProfileDTO update(@PathVariable Long id,@RequestBody ProfileDTO dto){
        return profileService.update(id,dto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        profileService.deleteById(id);
    }
}
