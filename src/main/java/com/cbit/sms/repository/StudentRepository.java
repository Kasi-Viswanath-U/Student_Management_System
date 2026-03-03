package com.cbit.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cbit.sms.entity.Student;


public interface StudentRepository extends JpaRepository<Student, Long>{

}
