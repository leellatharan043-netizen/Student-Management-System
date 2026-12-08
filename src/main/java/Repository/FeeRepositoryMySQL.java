package Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.leellatharan.sms.DuplicateFeeException;
import com.leellatharan.sms.DuplicateStudentException;
import com.leellatharan.sms.FeeNotFoundException;

import Model.Fee;

public class FeeRepositoryMySQL implements FeeRepository {
	
	private final Connection connection;
	
	public FeeRepositoryMySQL(Connection connection)
	{
		this.connection=connection;
	}
	

    public void save(Fee fee) {
    	String sql="INSERT INTO fees(student_id,total_amount,paid_amount) VALUES(?,?,?)";
    	
    	try(PreparedStatement pr= connection.prepareStatement(sql))
    	{
    		pr.setInt(1, fee.getStudentId());
    		pr.setBigDecimal(2,fee.getTotalAmount());
    		pr.setBigDecimal(3,fee.getPaidAmount());
    		
    		int rowsAffected=pr.executeUpdate();
    		
    		if(rowsAffected==0)
    		{
    			throw new RuntimeException("Failed to save fee details");
    		}
    	}catch(SQLException e)
    	{
    		if(e.getErrorCode()==1062)
			{
				throw new DuplicateFeeException("Duplicate fee entry is not allowed",e);
			}
    		throw new RuntimeException("Failed to save fee details",e);
    	}
    }
	
	public Fee findByStudentId(int studentId) {
        String sql="SELECT student_id,total_amount,paid_amount FROM Fees WHERE student_id=?";
    	
    	try(PreparedStatement pr= connection.prepareStatement(sql))
    	{
    		pr.setInt(1,studentId);
    		
    		ResultSet rs=pr.executeQuery();
    		Fee fee=null;
    		if(rs.next())
    		{
    			fee=new Fee(rs.getInt("student_id"),rs.getBigDecimal("total_amount"),rs.getBigDecimal("paid_amount"));
    		}
    		
    		else {
    		    throw new FeeNotFoundException("Fee details not found for student ID: " + studentId);
    		}
    		
    		return fee;
    	}catch(SQLException e)
    	{
    		throw new RuntimeException("Failed to find fee details",e);
    	}
	}
	
	public List<Fee> findAll(){
		String sql="SELECT student_id,total_amount,paid_amount FROM Fees";
		
		List<Fee> fees=new ArrayList<>();
		
		try(PreparedStatement pr= connection.prepareStatement(sql))
		{
			ResultSet rs=pr.executeQuery();
			while(rs.next())
			{
				fees.add(new Fee(rs.getInt("student_id"),rs.getBigDecimal("total_amount"),rs.getBigDecimal("paid_amount")));
			}
			
			return fees;
		}
		catch(SQLException e)
		{
			throw new RuntimeException("Failed to retrive records",e);
		}
	}
	
	public void update(Fee fee) {
		
		this.findByStudentId(fee.getStudentId());
		String sql="UPDATE fees SET total_amount=?,paid_amount=? WHERE student_id=?";
		
		try(PreparedStatement pr= connection.prepareStatement(sql)){
			pr.setBigDecimal(1,fee.getTotalAmount());
			pr.setBigDecimal(2, fee.getPaidAmount());
			pr.setInt(3, fee.getStudentId());
			
			int rowsAffected=pr.executeUpdate();
		
		}catch(SQLException e)
		{
			throw new RuntimeException("Failed to update fee details",e);
		}
	}
	
	public boolean delete(int studentId) {
		String sql="DELETE FROM fees WHERE student_id=?";
		
		try(PreparedStatement pr= connection.prepareStatement(sql))
		{
			pr.setInt(1, studentId);
			
			int rowsAffected=pr.executeUpdate();
			
		return rowsAffected!=0;
		}catch(SQLException e)
		{
			throw new RuntimeException("Failed to delete fee details",e);
		}
		
	}
}
