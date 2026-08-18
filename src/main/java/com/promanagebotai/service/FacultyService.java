package com.promanagebotai.service;

import org.springframework.stereotype.Service;
import com.promanagebotai.entity.Faculty;
import com.promanagebotai.repository.FacultyRepository;
import java.util.List;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty saveFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }
}