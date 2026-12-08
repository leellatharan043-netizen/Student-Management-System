package Repository;

import java.sql.SQLException;
import java.util.List;

import Model.Student;

public interface StudentRepository {

	void save(Student student);
	
	List<Student> findAll();
	
	void update(Student student);
	
	boolean delete(int id);
	
	Student findById(int id);
	
	boolean existsById(int id);
}
