package testng;

import org.testng.annotations.Test;

public class AnnotationsExample extends BaseClass {
	
		
	@Test
	public void testcase1() {
		
		System.out.println("Inside Test case 1");
	}
	
	@Test
	public void testcase2() {
		
		System.out.println("Inside Test case 2");

	}
}
