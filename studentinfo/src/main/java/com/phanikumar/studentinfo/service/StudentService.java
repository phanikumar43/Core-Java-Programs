
package com.phanikumar.studentinfo.service;

import java.util.List;
import com.phanikumar.studentinfo.model.Student;

public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Integer stno);

    Student updateStudent(Integer stno, Student student);

    void deleteStudent(Integer stno);
}
