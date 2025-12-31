
	package com.springboot.controller;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

	import com.springboot.model.Student;
	import com.springboot.service.StudentService;

	@RestController
	@RequestMapping("/students")
	public class StudentController {

	    @Autowired
	    private StudentService studentService;

	    // CREATE student
	    @PostMapping
	    public Student createStudent(@RequestBody Student student) {
	        return studentService.saveStudent(student);
	    }

	    // GET all students
	    @GetMapping
	    public List<Student> getAllStudents() {
	        return studentService.getAllStudents();
	    }

	    // GET student by ID
	    @GetMapping("/{id}")
	    public Student getStudentById(@PathVariable Long id) {
	        return studentService.getStudentById(id);
	    }

	    // UPDATE student
	    @PutMapping("/{id}")
	    public Student updateStudent(
	            @PathVariable Long id,
	            @RequestBody Student student) {
	        return studentService.updateStudent(id, student);
	    }

	    // DELETE student
	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable Long id) {
	        studentService.deleteStudent(id);
	        return "Student deleted successfully";
	    }
	}


