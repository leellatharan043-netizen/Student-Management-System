package Manager;


import java.util.ArrayList;
import java.util.Map;

import com.leellatharan.sms.DuplicateStudentException;
import com.leellatharan.sms.StudentIdMismatchException;
import com.leellatharan.sms.StudentNotFoundException;
import java.util.List;

import Model.Student;

public class StudentManager {

private Map<Integer,Student> students;

   public StudentManager(Map<Integer,Student> students)
   {
	   this.students=students;
   }
	
	public void addStudent(Student currentStudent)
	{
		 if(currentStudent == null)
		        throw new IllegalArgumentException("Student cannot be null");

		    if(students.containsKey(currentStudent.getStudentId()))
		        throw new DuplicateStudentException("Duplicate student cannot be added");

		students.put(currentStudent.getStudentId(),currentStudent);
	    
		
	}
	
	public List<Student> getAllStudents()
	{ 
	
		return new ArrayList<>(students.values());
	}
	
	public Student findStudentById(int id)
	{
		return students.get(id);
	}
	

	public void updateStudent(int studentId,Student newStudent)
	{
		if(newStudent ==null)
			throw new IllegalArgumentException("Student cannot be null");
		
		if(studentId!=newStudent.getStudentId())
			throw new StudentIdMismatchException("Enter same student ID");
		
		if(!students.containsKey(studentId))
			throw new StudentNotFoundException("Student not found");
		
		students.put(studentId, newStudent);
			
	}
}
