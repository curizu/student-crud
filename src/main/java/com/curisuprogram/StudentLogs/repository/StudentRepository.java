package com.curisuprogram.StudentLogs.repository;

import com.curisuprogram.StudentLogs.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
