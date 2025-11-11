@GetMapping("/getStudentById/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable("id") int id) {
		logger.debug("Featching Student deatils by id");
		Optional<Student> student = service.getStudentById(id);
		if (student.isPresent()) {
			return ResponseEntity.ok(student.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
	
	//	public Student addStudent(Validation validation) throws
//	  EmailAndNumberAlreadyExistException { // Check if a student with the same
//	  email and number already exists Optional<Student> existingStudentNumberCheck
//	  = repository.findByEmailAndNumber(validation.getEmail(),
//	  validation.getNumber()); Optional<Student> existingStudent =
//	  repository.findByEmailAndNumber(validation.getEmail(),
//	  validation.getNumber()); if (existingStudent.isPresent()) { throw new
//	  EmailAndNumberAlreadyExistException("A student with the same email and number already exists."
//	  ); } // Build and save the new student Student student = Student.build(0,
//	  validation.getName(), validation.getGender(), validation.getAge(),
//	  validation.getCity(), validation.getEmail(), validation.getNumber(),
//	  validation.getCompany(), validation.getSalary(), validation.getCountry());
//	  return repository.save(student); }


public Student addStudent(Validation validation) throws EmailAndNumberAlreadyExistException {
		// Check if a student with the same email and number already exists
		Optional<Student> existingStudentNumberCheck = repository.findByEmailAndNumber(validation.getEmail(),
				validation.getNumber());
		
		Optional<Student> existingStudent = repository.findByEmailAndNumber(validation.getEmail(),
				validation.getNumber());

		if (existingStudent.isPresent()) {
			throw new EmailAndNumberAlreadyExistException("A student with the same email and number already exists.");
		}

		// Build and save the new student
		Student student = Student.build(0, validation.getName(), validation.getGender(), validation.getAge(),
				validation.getCity(), validation.getEmail(), validation.getNumber(), validation.getCompany(),
				validation.getSalary(), validation.getCountry());
		return repository.save(student);
	}
	
	=====================================
	public Student updateStudentDetails(int id, Student updatedStudent) {
		Student existingStudent = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
		// Update existing student details
		existingStudent.setName(updatedStudent.getName());
		existingStudent.setGender(updatedStudent.getGender());
		existingStudent.setAge(updatedStudent.getAge());
		existingStudent.setCity(updatedStudent.getCity());
		existingStudent.setEmail(updatedStudent.getEmail());
		existingStudent.setNumber(updatedStudent.getNumber());
		existingStudent.setCompany(updatedStudent.getCompany());
		existingStudent.setSalary(updatedStudent.getSalary());
		existingStudent.setCountry(updatedStudent.getCountry());

		// Save the updated student to the database
		return repository.save(existingStudent);
	}