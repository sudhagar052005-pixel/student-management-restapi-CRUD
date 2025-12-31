package com.springboot.service;

import java.util.Optional;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.model.Student;
import com.springboot.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
		
	}
	
	public Student getStudentById(Long id) {
		Optional<Student> student = studentRepository.findById(id);
		if(student.isPresent()) {
			return student.get();
		}
		else {
			throw new RuntimeException("Student not found with id:"+id);
		}
	}
	public Student updateStudent(Long id, Student studentDetails) {
		Student student = getStudentById(id);
		student.setName(studentDetails.getName());
		student.setAge(studentDetails.getAge());
		student.setCollege(studentDetails.getCollege());
		student.setDept(studentDetails.getDept());
		student.setFees(studentDetails.getFees());
		student.setEmail(studentDetails.getEmail());
		student.setCity(studentDetails.getCity());
		
		return studentRepository.save(student);
	}
	public void deleteStudent(Long id) {
		Student student = getStudentById(id);
		studentRepository.delete(student);
	}

}
