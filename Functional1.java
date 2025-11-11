package com.springboot.master.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.springboot.master.dto.Validation;
import com.springboot.master.exception.EmailAlreadyExistsException;
import com.springboot.master.exception.EmailAndNumberAlreadyExistException;
import com.springboot.master.exception.NumberAlreadyExistsException;
import com.springboot.master.model.Student;
import com.springboot.master.repository.StudentRepository;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repository;

	// adding student details logic below
	public Student addStudent(Validation validation)
			throws EmailAlreadyExistsException, NumberAlreadyExistsException, EmailAndNumberAlreadyExistException {

		Optional<Student> existingStudentEmailAndNumber = repository.findByEmailAndNumber(validation.getEmail(),
				validation.getNumber());
		if (existingStudentEmailAndNumber.isPresent()) {
			throw new EmailAndNumberAlreadyExistException("Student with this email and number is alreay exist");
		}
		Optional<Student> existingStudentByEmail = repository.findByEmail(validation.getEmail());
		if (existingStudentByEmail.isPresent()) {
			throw new EmailAlreadyExistsException("A student with this email already exists.");
		}

		Optional<Student> existingStudentByNumber = repository.findByNumber(validation.getNumber());
		if (existingStudentByNumber.isPresent()) {
			throw new NumberAlreadyExistsException("A student with this number already exists.");
		}

		Student student = Student.build(0, validation.getName(), validation.getGender(), validation.getAge(),
				validation.getCity(), validation.getEmail(), validation.getNumber(), validation.getCompany(),
				validation.getSalary(), validation.getCountry());
		return repository.save(student);
	}

	// updating student details with id logic
	public Student updateStudentDetails(int id, Validation updatedValidation)
			throws EmailAlreadyExistsException, NumberAlreadyExistsException, EmailAndNumberAlreadyExistException {
		Student existingStudent = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

		// Validation for email and number
		Optional<Student> existingStudentEmailAndNumber = repository.findByEmailAndNumber(updatedValidation.getEmail(),
				updatedValidation.getNumber());
		if (existingStudentEmailAndNumber.isPresent() && existingStudentEmailAndNumber.get().getId() != id) {
			throw new EmailAndNumberAlreadyExistException("Student with this email and number already exists");
		}

		Optional<Student> existingStudentByEmail = repository.findByEmail(updatedValidation.getEmail());
		if (existingStudentByEmail.isPresent() && existingStudentByEmail.get().getId() != id) {
			throw new EmailAlreadyExistsException("A student with this email already exists.");
		}

		Optional<Student> existingStudentByNumber = repository.findByNumber(updatedValidation.getNumber());
		if (existingStudentByNumber.isPresent() && existingStudentByNumber.get().getId() != id) {
			throw new NumberAlreadyExistsException("A student with this number already exists.");
		}

		existingStudent.setName(updatedValidation.getName());
		existingStudent.setGender(updatedValidation.getGender());
		existingStudent.setAge(updatedValidation.getAge());
		existingStudent.setCity(updatedValidation.getCity());
		existingStudent.setEmail(updatedValidation.getEmail());
		existingStudent.setNumber(updatedValidation.getNumber());
		existingStudent.setCompany(updatedValidation.getCompany());
		existingStudent.setSalary(updatedValidation.getSalary());
		existingStudent.setCountry(updatedValidation.getCountry());

		return repository.save(existingStudent);
	}

	// fetching list of all the student details from the database logic
	public List<Student> getAllStudents() {
		return repository.findAll();
	}

	// fetching list of particular records by id logic
	public Optional<Student> getStudentById(int id) {
		return repository.findById(id);
	}

	// deleting particular student details by id logic
	public boolean deleteById(int id) {
		if (repository.existsById(id)) {
			repository.deleteById(id);
			return true;
		}
		return false;
	}

	// deleting all student records logic
	public void deleteAllStudents() {
		repository.deleteAll();
	}

	// counting how many student have in database logic
	public int countTotalNumberOfStudentsInTable() {
		return repository.countTotalNumberOfStudentsInTable();
	}

	// fetching list of all the student details logic
	public List<Student> listOfStudent() {
		return repository.listOfStudent();
	}
}
