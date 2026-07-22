package com.practice;

import org.testng.annotations.Test;

 class TestDemo1 extends SampleBaseClass {
	@Test
	public void testScript1() {
		System.out.println("add User1");
	}
	@Test
	public void testScript2() {
		System.out.println("edit user1");
	}

}

 class TetsDemo2 extends SampleBaseClass{
	@Test
	public void testDemoScript1() {
		System.out.println("add demo User1");
	}
	@Test
	public void testDemoScript2() {
		System.out.println("edit demo User1");
	}


}
