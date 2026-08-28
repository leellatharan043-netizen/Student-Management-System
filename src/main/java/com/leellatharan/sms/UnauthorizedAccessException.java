package com.leellatharan.sms;

public class UnauthorizedAccessException extends RuntimeException {

	public UnauthorizedAccessException(String message)
	{
		super(message);
	}
}
