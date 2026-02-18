package com.InterviewExam.StudentsManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.InterviewExam.StudentsManagementSystem.entity.Student;
import com.InterviewExam.StudentsManagementSystem.service.StudentService;

@org.springframework.stereotype.Controller // --rest Api cannot be handled with this controller
public class Controller {

	@Autowired
	private StudentService service;

	@GetMapping("/home")
	public String home() {

		return "home"; // view page html file
	}

//	@GetMapping("/students")
//	public String getAllStudents(Model model) {
//		model.addAttribute("students", service.getAllStudents());
//		return "students";
//	}
	@GetMapping("/students")
	public String listStudents(@RequestParam(required = false) String keyword, Model model) {

		List<Student> students;

		if (keyword != null && !keyword.isBlank()) {
			students = service.searchStudents(keyword);
		} else {
			students = service.getAllStudents();
		}

		model.addAttribute("students", students);
		model.addAttribute("keyword", keyword);

		return "students";
	}

	@GetMapping("students/new")
	public String createStudentForm(Model model) {
		Student student = new Student();// To hold student Obj
		model.addAttribute("student", student);

		return "create-student";
	}

	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		service.saveStudent(student);
		return "redirect:/students";
	}

	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable int id, Model model) {

		model.addAttribute("student", service.getById(id));
		return "edit_student";
	}

	@PostMapping("/students/edit/{id}")
	public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
		Student existingStudent = service.getById(id);

		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastname(student.getLastname());
		existingStudent.setEmail(student.getEmail());
		service.saveStudent(existingStudent);
		return "redirect:/students";
	}

	@GetMapping("/students/{id}")
	public String deleteById(@PathVariable int id) {
		service.deleteById(id);
		return "redirect:/students";
	}

	@GetMapping("/students/search")
	public String searchStudents(@RequestParam(required = false) String keyword,
			RedirectAttributes redirectAttributes) {

		redirectAttributes.addAttribute("keyword", keyword);
		return "redirect:/students";
	}

}
