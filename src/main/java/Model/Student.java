package Model;

import com.leellatharan.sms.InvalidStudentException;
import com.leellatharan.sms.util.Validator;

import enums.StudentStatus;

public class Student {

	private final int studentId;
	private final String name;
	private final int age;
	private final String email;
	private final StudentStatus status;
	
	public static Student fromDatabase(int studentId,String name,int age,String email,StudentStatus status)
	{
		return new Student(studentId,name,age,email,status);
	}
	
	public Student(int studentId,String name,int age,String email)
	{
		this(studentId,name,age,email,StudentStatus.ACTIVE);
	}
	
	private Student(int studentId,String name,int age,String email,StudentStatus status)
	{
		if(studentId<=0)
			throw new InvalidStudentException("Student ID must be positive");
		
		if(name == null)
			throw new InvalidStudentException("Student name should not be empty");
			
		String trimname=name.trim();
		if(trimname.isEmpty())
			throw new InvalidStudentException("Student name should not be empty");
		
		validateAge(age);
		
		if(status==null)
			throw new InvalidStudentException("Student status cannot be null");
		
		this.email=prepareEmail(email);
		this.studentId = studentId;
		this.name = trimname;
		this.age = age;
		this.status=status;
	}
	
	
	private static String prepareEmail(String email)
	{
		if(email == null)
		{
			throw new InvalidStudentException("Email should not be empty");
		}
		
		String trimEmail = email.trim();
		if(!Validator.isValidEmail(trimEmail))
			throw new InvalidStudentException("format is not valid");
		return trimEmail;
	}
	
	private static void validateAge(int age)
	{
		if(age<=0 || age>=100)
			throw new InvalidStudentException("Student age must be positive and under 100");
	}
	
	public int getStudentId()
	{
		return studentId;
	}
	
	public String getName()
	{
		return name;
	}
	
	public int getAge()
	{
		return age;
	}
	
	public String getEmail()
	{
		return email;
	}
	
	public StudentStatus getStatus()
	{
		return status;
	}
	public Student updateDetails(String name,int age,String email)
	{
		return new Student(this.studentId,name,age,email,this.status);
	}
	
	public Student deactivate()
	{
		return new Student(this.studentId,this.name,this.age,this.email,StudentStatus.INACTIVE);
	}
}
