package Repository;

import java.util.List;

import Model.Fee;

public interface FeeRepository {

	void save(Fee fee);
	
	Fee findByStudentId(int studentId);
	
	List<Fee> findAll();
	
	void update(Fee fee);
	
	boolean delete(int studentId);
}
