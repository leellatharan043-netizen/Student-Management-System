package com.leellatharan.sms;

public class StudentAlreadyInactiveException extends RuntimeException{

	public StudentAlreadyInactiveException(String message)
	{
		super(message);
	}
	public StudentAlreadyInactiveException(String message,Throwable cause)
	{
		super(message,cause);
	}
}
