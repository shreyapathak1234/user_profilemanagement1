package com.userprofileManagement1.user_profilemanagement1.Repository;

import com.userprofileManagement1.user_profilemanagement1.Entity.ProfileEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity,Long> {

}
