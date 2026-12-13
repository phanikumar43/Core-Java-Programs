
package com.phanikumar.studentinfo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_info")
public class Student {

    @Id
    private Integer stno;

    private String name;

    private Integer marks;

    public Student() {
    }

    public Student(Integer stno, String name, Integer marks) {
        this.stno = stno;
        this.name = name;
        this.marks = marks;
    }

    public Integer getStno() {
        return stno;
    }

    public void setStno(Integer stno) {
        this.stno = stno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }
}