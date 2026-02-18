package com.InterviewExam.StudentsManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.InterviewExam.StudentsManagementSystem.entity.Student;

@Repository
public interface Studentrepository extends JpaRepository<Student, Integer> {
	List<Student> findAllByOrderByIdAsc();

	List<Student> findByFirstNameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(
			String keyword, String keyword2, String keyword3);

}
