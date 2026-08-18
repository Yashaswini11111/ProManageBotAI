package com.promanagebotai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.promanagebotai.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

}