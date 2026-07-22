package com.practice;

import org.testng.annotations.Test;

public class LearningPriority {
	public class Member {
		@Test(priority = 1)
		public void addNewMember() {
			System.out.println("New Member Added");
		}

		@Test(priority = 2)
		public void editAddedMember() {
			System.out.println("The Details Of Added Member is Changed ");
		}
		
		@Test(priority = 3)
		public void deleteAddedMember() {
			System.out.println("The Added Member Has Been Succefully Deleted ");
		}
		
		
	}


}
