package com.promanagebotai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.promanagebotai.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}