package com.assessment.entity;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.*;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String courseName;
    
    private String trainer;

   
	@ManyToMany(mappedBy = "courses")
    private Set<Student> students = new HashSet<>();

    public Course() {}

    public Course(String courseName, String trainer) {
        this.courseName = courseName;
        this.trainer=trainer;
    }

    public int getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public String getTrainer() {
		return trainer;
	}

	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}

}
