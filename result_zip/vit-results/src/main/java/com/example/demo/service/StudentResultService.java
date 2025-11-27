package com.example.demo.service;

import com.example.demo.model.StudentResult;
import com.example.demo.repo.StudentResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentResultService {

    private final StudentResultRepository repo;

    public StudentResultService(StudentResultRepository repo) {
        this.repo = repo;
    }

    // ✅ Save or update a student result
    public StudentResult save(StudentResult s) {
        s.computeTotalsAndCgpa();
        return repo.save(s);
    }

    // ✅ Get all students
    public List<StudentResult> findAll() {
        return repo.findAll();
    }

    // ✅ Find student by ID
    public StudentResult findById(Long id) {
        Optional<StudentResult> optional = repo.findById(id);
        return optional.orElse(null);
    }

    // ✅ Optional extra: Find by PRN
    public StudentResult findByPrn(String prn) {
        return repo.findByPrn(prn);
    }

    // ✅ Optional: Delete a student
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
