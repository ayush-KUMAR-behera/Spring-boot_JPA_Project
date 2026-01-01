package com.ayush.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayush.Entity.Emp;

public interface EmpRepository extends JpaRepository<Emp, Integer> {

}
