package com.leellatharan.sms;

public class StudentUpdateNotAllowedException extends RuntimeException{
	
	public StudentUpdateNotAllowedException(String message)
	{
		super(message);
	}
	public StudentUpdateNotAllowedException(String message,Throwable cause)
	{
		super(message,cause);
	}

}
