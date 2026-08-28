package com.leellatharan.sms.util;

public class Validator {

	private static final String EMAIL_REGEX = ".+@.+\\..{2,}";
	
	public static boolean isValidEmail(String email)
	{
		return email!= null && email.trim().matches(EMAIL_REGEX);
	}
}
