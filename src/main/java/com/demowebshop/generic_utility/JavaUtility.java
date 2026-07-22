package com.demowebshop.generic_utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;

public class JavaUtility {
	
	//Time Stamp
	public String getTimeStamp() 
	{
		  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH_mmss");
	     return  LocalDateTime.now().format(formatter);
	}
	
   //Random Number
	public int getRandomNumber(int boundary) 
	{
		Random random=new Random();
		return random.nextInt(boundary);
	}
	
	//Unique Value
	public String getUniqueValue() 
	{
		return UUID.randomUUID().toString();
	}
	 
}
