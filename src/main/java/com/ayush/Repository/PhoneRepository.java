package com.ayush.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayush.Entity.Phone;

public interface PhoneRepository extends JpaRepository<Phone,Long> {

}
