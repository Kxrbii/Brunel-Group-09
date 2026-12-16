/* 
 * This is a test space for Assigning each LED on the SwiftBot as a constant
 * Also to assign each LED to a button and assign it to a variable to be called throughout 
 */
import swiftbot .*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class test 
{
	public static void main(String[] args)
	{
		Colours colour = Colours.Red;
		System.out.println(colour); //Will refer to the enum class and specifically find the element attached via dot syntax.
	}
}	

enum Colours {
	Red("The LED colour is Red"),	
	/*
	 * Red is an element of the enum(List of constants) 'Colours'
	 * */
	
	Green("The LED colour is Green"),
	/*
	 * Green is an element of the enum(List of constants) 'Colours'
	 * */
	
	Blue("The LED colour is Blue"),
	/*
	 * Blue is an element of the enum(List of constants) 'Colours'
	 * */
	
	Yellow("The LED colour is Yellow");
	/*
	 * Yellow is an element of the enum(List of constants) 'Colours'
	 * */
	
	private String description;
	
	private Colours(String description)
	{
		this.description = description;
	}
}


		

