package Model;

import java.math.BigDecimal;

import com.leellatharan.sms.InvalidFeeException;

import enums.FeeStatus;

public class Fee {

	private final int studentId;
	private final BigDecimal totalAmount;
	private final BigDecimal paidAmount;
	
	public Fee(int studentId,BigDecimal totalAmount,BigDecimal paidAmount)
	{
		if(studentId<=0)
			throw new InvalidFeeException("Student ID should be positive");
		
		if(totalAmount==null || totalAmount.compareTo(BigDecimal.ZERO)<=0)
			throw new InvalidFeeException("Total amount cannot be zero or negative");
		
		if(paidAmount==null || paidAmount.compareTo(BigDecimal.ZERO)<0)
			throw new InvalidFeeException("Paid amount cannot negative");
		
		validatePaidAmount(totalAmount,paidAmount);
		
		
		this.studentId=studentId;
		this.totalAmount=totalAmount;
		this.paidAmount=paidAmount;
	}
	
	private static void validatePaidAmount(BigDecimal totalAmount,BigDecimal paidAmount)
	{
		if(totalAmount.compareTo(paidAmount)<0)
			throw new InvalidFeeException("Amount paid cannot exceed total amount");
	}
	

	
	public FeeStatus getStatus()
	{
		FeeStatus status;
		if(paidAmount.compareTo(BigDecimal.ZERO)==0)
		{
		       status=FeeStatus.UNPAID;
		}
		
		else if(paidAmount.compareTo(totalAmount)<0)
		{
			status=FeeStatus.PARTIAL;
		}
		
		else
		{
			status=FeeStatus.PAID;
		}
		
		return status;
	}
	
	

	
	public int getStudentId()
	{
		return studentId;
	}
	
	public BigDecimal getTotalAmount()
	{
		return totalAmount;
	}
	
	public BigDecimal getPaidAmount()
	{
		return paidAmount;
	}
}
