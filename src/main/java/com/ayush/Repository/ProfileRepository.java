package com.ayush.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayush.Entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Integer> {

}
