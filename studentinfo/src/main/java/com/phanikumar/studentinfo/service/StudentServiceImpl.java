
package com.phanikumar.studentinfo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.phanikumar.studentinfo.model.Student;
import com.phanikumar.studentinfo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Integer stno) {
        return studentRepository.findById(stno)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Student not found: " + stno));
    }

    @Override
    public Student updateStudent(Integer stno, Student student) {
        Student existing = getStudentById(stno);

        existing.setName(student.getName());
        existing.setMarks(student.getMarks());

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Integer stno) {
        Student existing = getStudentById(stno);
        studentRepository.delete(existing);
    }
}
