package com.leellatharan.sms.util;

import java.util.Scanner;

import java.util.InputMismatchException;

public class InputHandler {

	private Scanner sc;
	
	public InputHandler(Scanner sc)
	{
		this.sc = sc;
	}
	
	public int readInt()
	{
		while(true) {
		
		try {
			int input = sc.nextInt();
			sc.nextLine();
			return input;
		}
		
		catch(InputMismatchException e)
		{
			System.out.println("Invalid Input");
			sc.nextLine();
		}
		
		}
	}
	
	
	public String readString()
	{
			
	    String input = sc.nextLine();
		return input;

	}
	
	
}
