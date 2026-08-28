package Manager;

import java.util.Map;

import com.leellatharan.sms.DuplicateFeeException;
import com.leellatharan.sms.FeeNotFoundException;
import com.leellatharan.sms.StudentIdMismatchException;

import Model.Fee;

public class FeeManager {

	private Map<Integer,Fee> fees;
	
	public FeeManager(Map<Integer,Fee> fees)
	{
		this.fees=fees;
	}
	
	public void addFee(Fee fee)
	{
		if(fee==null)
			throw new IllegalArgumentException("Fee cannot be null");
		if(fees.containsKey(fee.getStudentId()))
		{
			throw new DuplicateFeeException("Duplicate payment is not allowed");
		}
		
		fees.put(fee.getStudentId(), fee);
	}
	
	public void updateFee(int studentId,Fee fee)
	{
		if(fee==null)
			throw new IllegalArgumentException("Fee cannot be null");

		
		if(studentId != fee.getStudentId())
		{
			throw new StudentIdMismatchException("Enter the same student ID");
		}
		
		else if(!fees.containsKey(studentId))
		{
			throw new FeeNotFoundException("Fees does not exist");
		}
		
	    fees.put(studentId, fee);
			
		
	}
	
	public Fee findFeeByStudentId(int studentId) {
		
		return fees.get(studentId);
	}
}
