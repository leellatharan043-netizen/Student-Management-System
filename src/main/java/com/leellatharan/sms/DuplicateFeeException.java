package com.leellatharan.sms;

public class DuplicateFeeException extends RuntimeException{

	public DuplicateFeeException(String message)
	{
		super(message);
	}
	public DuplicateFeeException(String message,Throwable cause)
	{
		super(message,cause);
	}
	
}
