
package com.phanikumar.studentinfo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.phanikumar.studentinfo.model.Student;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {

}
