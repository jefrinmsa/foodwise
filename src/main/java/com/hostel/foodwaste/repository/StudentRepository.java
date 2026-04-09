package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByHostelId(Long hostelId);
}
