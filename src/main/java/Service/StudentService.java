package Service;

import Model.Fee;
import Model.Student;

import com.leellatharan.sms.StudentNotEnrolledException;
import com.leellatharan.sms.StudentNotFoundException;
import com.leellatharan.sms.UnauthorizedAccessException;
import java.util.List;
import Manager.FeeManager;
import Manager.StudentManager;
import enums.FeeStatus;
import enums.StudentStatus;
import enums.UserRole;

public class StudentService {

private final StudentManager studentManager;
private final FeeManager feeManager;
	
	public StudentService(StudentManager studentManager,FeeManager feeManager)
	{
		this.studentManager=studentManager;
		this.feeManager=feeManager;
	}
	
	public void addStudent(Student student)
	{
		if(student==null)
			throw new IllegalArgumentException("Student cannot be null");
		
		Fee fee=feeManager.findFeeByStudentId(student.getStudentId());
		
		if(fee==null)
		{
			throw new StudentNotEnrolledException("Student not enrolled:Fee details not found");
		}
		
	
		if(fee.getStatus()!=FeeStatus.PAID)
		{
			throw new StudentNotEnrolledException("Student not enrolled:Fees not paid");
		}
		
		studentManager.addStudent(student);
		
	}
	
  	public Student findStudent(UserRole role,int id)
	{
  		if(role!=UserRole.FACULTY)
  		{
  			throw new UnauthorizedAccessException("Only faculty is allowed to access.");
  		}
  		
  		Student student=studentManager.findStudentById(id);
  		
  		if(student==null)
  			throw new StudentNotFoundException("Student does not exist");
  		
  		return student;
  		
		
	}
	
	public void deactivateStudent(int id)
	{
		Student student=studentManager.findStudentById(id);
		
		if(student==null)
		{
			throw new StudentNotFoundException("Student does not exist");
		}
		
		if(student.getStatus()==StudentStatus.INACTIVE)
		{
			return;
		}
		
		Student inactiveStudent=student.deactivate();
		
		studentManager.updateStudent(id, inactiveStudent);
		
	}
	
	public void updateStudent(int StudentId,String name,int age,String email)
	{
		Student existingStudent =studentManager.findStudentById(StudentId);
		
		if(existingStudent==null)
			throw new StudentNotFoundException("Student does not exist");
		
		Student newStudent=existingStudent.updateDetails(name, age, email);
		
		studentManager.updateStudent(StudentId, newStudent);
	}
	
	public List<Student> getAllStudents(){
		return studentManager.getAllStudents();
	}
}
