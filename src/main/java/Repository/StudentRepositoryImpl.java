package Repository;



import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.leellatharan.sms.DuplicateStudentException;
import com.leellatharan.sms.StudentNotFoundException;

import Model.Student;

public class StudentRepositoryImpl implements StudentRepository{

	private final Map<Integer,Student> students;
	
	
	public StudentRepositoryImpl(Map<Integer,Student> students)
	{
		this.students=students;
	}
	
	public void save(Student student)
	{
		int id=student.getStudentId();
		
		
		if(!students.containsKey(id))
		{
			students.put(id, student);
		}
		
		else
		{
			throw new DuplicateStudentException("Student already exists");
		}
	}
	
	public boolean existsById(int id)
	{
		return students.containsKey(id);
	}
	
	
	public Student findById(int id)
	{
		if(students.containsKey(id))
		{
			return students.get(id);
		}
		
		else
		{
			throw new StudentNotFoundException("For the given ID student is not found");
		}
	}
	
	public List<Student> findAll()
	{
		
		return students.values()
		               .stream()
			           .collect(Collectors.toList());
	}
	
	public void update(Student student)
	{
	     if(students.containsKey(student.getStudentId()))
	     {
	    	 students.put(student.getStudentId(), student);
	     }
	     
	     else
	     {
	    	 throw new StudentNotFoundException("Student does not exist Update failed");
	     }
	}
	
	public boolean delete(int id)
	{
		Student student=students.remove(id);
		
		return student!=null;
	}
	
}
