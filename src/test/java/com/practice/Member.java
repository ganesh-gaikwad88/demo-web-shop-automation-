package com.practice;

import org.testng.annotations.Test;

public class Member {
	@Test
	public void addNewMember() {
		System.out.println("New Member Added");
	}

	@Test
	public void editAddedMember() {
		System.out.println("The Details Of Added Member is Changed ");
	}
	
	@Test
	public void deleteAddedMember() {
		System.out.println("The Added Member Has Been Succefully Deleted ");
	}
	
	
}
