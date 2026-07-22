package com.practice;

import org.testng.annotations.Test;

public class LearningThreadPoolSize {
	public class Member {
		@Test(priority = 1,invocationCount = 5,threadPoolSize = 3)
		public void addNewMember() {
			System.out.println("New Member Added");
		}

		@Test(priority = 2,invocationCount = 3,threadPoolSize = 2)
		public void editAddedMember() {
			System.out.println("The Details Of Added Member is Changed ");
		}
		
		@Test(priority = 3,invocationCount = 2,threadPoolSize = 1)
		public void deleteAddedMember() {
			System.out.println("The Added Member Has Been Succefully Deleted ");
		}
		
		
	}

}
