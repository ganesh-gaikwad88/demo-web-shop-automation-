package com.practice;

import org.testng.annotations.Test;

public class LearningDependensOn {
	
	@Test
	public void parents() {
		System.out.println("--Parents are Parenting");
	}
	@Test(dependsOnMethods = "parents")
	public void children() {
		System.out.println("--Children are Annoying--");
	}
	
	@Test(dependsOnMethods ={"parents,children"} )
	public void grandParents() {
		System.out.println("--GrandParents Are Playing with children--");
	}

}
