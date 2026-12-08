package Repository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.leellatharan.sms.DuplicateFeeException;
import com.leellatharan.sms.FeeNotFoundException;

import Model.Fee;

public class FeeRepositoryImpl implements FeeRepository {

	private final Map<Integer,Fee> fees;
	
  	public FeeRepositoryImpl(Map<Integer,Fee> fees)
	{
		this.fees=fees;
	}
	
	public void save(Fee fee)
	{
		int studentId=fee.getStudentId();
		
		if(!fees.containsKey(studentId))
		{
			fees.put(studentId, fee);
		}
		
		else
		{
			throw new DuplicateFeeException("Fee already exists");
		}
	}
	
	public Fee findByStudentId(int studentId)
	{
		if(fees.containsKey(studentId))
		{
			return fees.get(studentId);
		}
		
		else
		{
			throw new FeeNotFoundException("Fee does not exists");
		}
	}
	
	public List<Fee> findAll()
	{
		return fees.values()
				   .stream()
				   .collect(Collectors.toList());
	}
	
	public void update(Fee fee)
	{
		int studentId=fee.getStudentId();
		
		if(fees.containsKey(studentId))
		{
			fees.put(studentId, fee);
		}
		
		else
		{
			throw new FeeNotFoundException("Fee does not exists");
		}
	}
	
	public boolean delete(int studentId)
	{
		return fees.remove(studentId)!=null;
	}
}
