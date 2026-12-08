package Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.leellatharan.sms.DuplicateStudentException;
import com.leellatharan.sms.StudentNotFoundException;

import Model.Student;
import enums.FeeStatus;
import enums.StudentStatus;

public class StudentRepositoryMySQL implements StudentRepository {

	private final Connection connection;
	
	public StudentRepositoryMySQL(Connection connection)
	{
		this.connection=connection;
	}
	
	
	public void save(Student student)
	{
		String sql="INSERT INTO students(student_id,name,age,email,status) VALUES(?,?,?,?,?)";
		
		try(PreparedStatement pr=connection.prepareStatement(sql))
		{
			pr.setInt(1,student.getStudentId());
			pr.setString(2, student.getName());
			pr.setInt(3, student.getAge());
			pr.setString(4,student.getEmail());
			pr.setString(5,student.getStatus().name());
			
			int rowsAffected=pr.executeUpdate();
			
			if(rowsAffected==0)
			{
				throw new  RuntimeException("Failed to save student");
			}
		}catch(SQLException e)
		{
			if(e.getErrorCode()==1062)
			{
				if(e.getMessage().contains("students.PRIMARY"))
				{
					throw new DuplicateStudentException("Duplicate student entry is not allowed",e);
				}
				
				else if(e.getMessage().contains("students.email"))
				{
					throw new DuplicateStudentException("Duplicate email entry is not allowed",e);
				}
			}
			throw new RuntimeException("Failed to save student", e);
		}
	}
	
	
	public Student findById(int id) {
		String sql="SELECT student_id,name,age,email,status FROM students WHERE student_id=?";
		Student student = null;
		
		try(PreparedStatement pr=connection.prepareStatement(sql))
		{
			pr.setInt(1,id);
			
			ResultSet rs=pr.executeQuery();
			
			if(rs.next())
			{
				student=Student.fromDatabase(rs.getInt("student_id"),rs.getString("name"),rs.getInt("age"),rs.getString("email"),StudentStatus.valueOf(rs.getString("status")));
			}
			else
			{
				throw new StudentNotFoundException("Failed to find student");
			}
			return student;
		}catch(SQLException e)
		{
			throw new RuntimeException("Failed to find student", e);
		}
	}
	
	public List<Student> findAll()
	{
		String sql="SELECT student_id,name,age,email,status FROM students";
		
		List<Student> students=new ArrayList<>();
		
		try(PreparedStatement pr=connection.prepareStatement(sql))
		{
			ResultSet rs=pr.executeQuery();
			
			while(rs.next())
			{
				students.add(Student.fromDatabase(rs.getInt("student_id"),rs.getString("name"),rs.getInt("age"),rs.getString("email"),StudentStatus.valueOf(rs.getString("status"))));
			}
			
			return students;
		}catch(SQLException e)
		{
			throw new RuntimeException("Failed to find students", e);
		}
	}
	
	public void update(Student student)
	{
		String sql="UPDATE students SET name=?,age=?,email=?,status=? WHERE student_id=?";
		
		try(PreparedStatement pr=connection.prepareStatement(sql))
		{
			pr.setString(1, student.getName());
			pr.setInt(2, student.getAge());
			pr.setString(3,student.getEmail());
			pr.setString(4,student.getStatus().name());
			pr.setInt(5,student.getStudentId());
			
			int rowsAffected=pr.executeUpdate();
			
			if(rowsAffected==0)
			{
				throw new  StudentNotFoundException("Student not found with ID: " + student.getStudentId());
			}
		}catch(SQLException e)
		{
			throw new RuntimeException("Failed to update student", e);
		}
	}
	
	public boolean delete(int id)
	{
		String sql="DELETE FROM students WHERE student_id=?";
		
		try(PreparedStatement pr=connection.prepareStatement(sql))
		{
			pr.setInt(1, id);
			int rowsAffected=pr.executeUpdate();
			if(rowsAffected==0)
				return false;
			
			return true;
		}
		catch(SQLException e)
		{
			
			throw new RuntimeException("Failed to delete student", e);
		}
	}
	
	public boolean existsById(int id) {
		String sql="SELECT EXISTS(SELECT 1 FROM students WHERE student_id=?)";
		
		try(PreparedStatement pr=connection.prepareStatement(sql))
		{
			pr.setInt(1, id);
			
			ResultSet rs=pr.executeQuery();
			boolean exists = false;
			if(rs.next())
			 exists=rs.getBoolean(1);
			
			return exists;
		}
		catch(SQLException e)
		{
			throw new RuntimeException("Failed to find student", e);
		}
	}
}
