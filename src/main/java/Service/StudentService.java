package Service;

import Model.Fee;
import Model.Student;
import Repository.StudentRepository;

import com.leellatharan.sms.FeeNotFoundException;
import com.leellatharan.sms.StudentAlreadyInactiveException;
import com.leellatharan.sms.StudentNotEnrolledException;
import com.leellatharan.sms.StudentUpdateNotAllowedException;
import com.leellatharan.sms.UnauthorizedAccessException;
import java.util.List;
import Repository.FeeRepository;
import enums.FeeStatus;
import enums.StudentStatus;
import enums.UserRole;

public class StudentService {

private final StudentRepository studentRepository;
private final FeeRepository feeRepository;
	
	public StudentService(StudentRepository studentRepository,FeeRepository feeRepository)
	{
		this.studentRepository=studentRepository;
		this.feeRepository=feeRepository;
	}
	
	public void addStudent(Student student)
	{
		if(student==null)
			throw new IllegalArgumentException("Student cannot be null");
		Fee fee;
		
		try {
		 fee=feeRepository.findByStudentId(student.getStudentId());
		}catch(FeeNotFoundException e)
		{
			throw new StudentNotEnrolledException("Student not enrolled:Fee details not found");
		}
		
	
		if(fee.getStatus()!=FeeStatus.PAID)
		{
			throw new StudentNotEnrolledException("Student not enrolled:Fees not paid");
		}
		
		studentRepository.save(student);
		
	}
	
  	public Student findStudent(UserRole role,int id)
	{
  		if(role!=UserRole.FACULTY)
  		{
  			throw new UnauthorizedAccessException("Only faculty is allowed to access.");
  		}
  		
  		Student student=studentRepository.findById(id);
  		
  		return student;
  		
		
	}
	
	public void deactivateStudent(int id)
	{
		Student student=studentRepository.findById(id);
		
		if(student.getStatus()==StudentStatus.INACTIVE)
		{
			throw new StudentAlreadyInactiveException("Student is already inactive.");
		}
		
		Student inactiveStudent=student.deactivate();
		
		studentRepository.update(inactiveStudent);
		
	}
	
	public void updateStudent(int id,String name,int age,String email)
	{
		Student existingStudent =studentRepository.findById(id);
		if(existingStudent.getStatus() == StudentStatus.INACTIVE)
		{
		    throw new StudentUpdateNotAllowedException("Inactive student cannot be updated");
		}
		
		Student newStudent=existingStudent.updateDetails(name, age, email);
		
		studentRepository.update(newStudent);
	}
	
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
	}
	
	
	public void addFee(Fee fee)
	{
		if(fee==null)
		{
			throw new IllegalArgumentException("Fee cannot be null");
		}
		
		feeRepository.save(fee);
	}
}
