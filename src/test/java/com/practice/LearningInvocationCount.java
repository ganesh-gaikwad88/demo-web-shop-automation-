package com.practice;

import org.testng.annotations.Test;

public class LearningInvocationCount {
	public class Member {
		@Test(priority = 1,invocationCount = 5)
		public void addNewMember() {
			System.out.println("New Member Added");
		}

		@Test(invocationCount = 2,priority = 2)
		public void editAddedMember() {
			System.out.println("The Details Of Added Member is Changed ");
		}
		
		@Test(invocationCount = 3,priority = 3)
		public void deleteAddedMember() {
			System.out.println("The Added Member Has Been Succefully Deleted ");
		}
		
		
	}


}
