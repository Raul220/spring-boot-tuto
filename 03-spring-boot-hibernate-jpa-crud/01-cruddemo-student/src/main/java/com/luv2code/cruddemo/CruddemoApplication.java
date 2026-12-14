package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.StudentDAO;
import com.luv2code.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner -> {
//			createStudent(studentDAO);

			createMultipleStudents(studentDAO);

//			readStudent(studentDAO);
			
//			findAllStudents(studentDAO);
			
//			findStudentByName(studentDAO);
			
//			updateStudent(studentDAO);
			
//			removeStudent(studentDAO);
			
//			removeAllSudents(studentDAO);
		};
	}

    private void removeAllSudents(StudentDAO studentDAO) {
        int removedRows = studentDAO.deleteAll();

		System.out.println("Rows deleted: " + removedRows);
    }

    private void removeStudent(StudentDAO studentDAO) {

		int deleteStudent = 3;

		studentDAO.delete(deleteStudent);
    }

    private void updateStudent(StudentDAO studentDAO) {

		Student student = studentDAO.findById(1);
		student.setEmail("raul.chez@luv2code.com");

		studentDAO.update(student);

		System.out.println("Student: " + student	);
        
    }

    private void findStudentByName(StudentDAO studentDAO) {
        List<Student> list = studentDAO.findByLastName("Capablanca");

		for(Student tempStudent: list) {
			System.out.println("Student: " + tempStudent);
		}
    }

    private void findAllStudents(StudentDAO studentDAO) {
		List<Student> students = studentDAO.findAll();

		for(Student tempStudent: students) {
			System.out.println("Student: " + tempStudent);
		}
    }

    private void readStudent(StudentDAO studentDAO) {

		Student tempStudent = new Student("Elena", "Isinbayeva", "elena.pertiga@luv2code.com");

		studentDAO.save(tempStudent);

		int savedStudentId = tempStudent.getId();

		Student savedStudent = studentDAO.findById(savedStudentId);

		System.out.println("Student: " + savedStudent);
        
    }

    private void createMultipleStudents(StudentDAO studentDAO) {
		System.out.println("Creating 3 students ...");
		Student tempStudent1 = new Student("Raul", "Capablanca", "raul.capablenca@luv2code.com");
		Student tempStudent2 = new Student("Ivan", "Pedroso", "ivan.pedroso@luv2code.com");
		Student tempStudent3 = new Student("Michael", "Phelps", "michael.phelps@luv2code.com");

		System.out.println("Saving the 3 students");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);
    }

    private void createStudent(StudentDAO studentDAO){

		System.out.println("Creating new student");
		Student tempStudent = new Student("Raul", "Capablanca", "raul.capablanca@luv2code.com");

		System.out.println("Saving the student ...");
		studentDAO.save(tempStudent);

		System.out.println("The created student id is: " + tempStudent.getId());
	}

}
