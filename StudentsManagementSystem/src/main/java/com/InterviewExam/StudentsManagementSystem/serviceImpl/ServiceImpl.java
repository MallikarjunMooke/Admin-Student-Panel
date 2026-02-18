package com.InterviewExam.StudentsManagementSystem.serviceImpl; //com.StudentsManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.InterviewExam.StudentsManagementSystem.entity.Student;
import com.InterviewExam.StudentsManagementSystem.repository.Studentrepository;
import com.InterviewExam.StudentsManagementSystem.service.StudentService;

@Service
public class ServiceImpl implements StudentService {

	@Autowired
	com.InterviewExam.StudentsManagementSystem.repository.Studentrepository Studentrepository; // Injection

	@Autowired
	private Studentrepository studentrepository;

	@Override
	public List<Student> getAllStudents() {
		List<Student> list = Studentrepository.findAllByOrderByIdAsc();
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		return Studentrepository.save(student);
	}

	@Override
	public Student getById(int id) {
		return Studentrepository.findById(id).get();
	}

	@Override
	public void deleteById(int id) {
		Studentrepository.deleteById(id);
	}

	@Override
	public List<Student> searchStudents(String keyword) {
		return studentrepository
				.findByFirstNameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword,
						keyword, keyword);
	}

}
