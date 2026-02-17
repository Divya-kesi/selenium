package AnnotationsDemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	
//	@Test
//	void test_hardassertions()
//	{
//		System.out.println("this is testing..");
//		System.out.println("this is testing..");
//		
//		Assert.assertEquals(1, 2);
//		
//		System.out.println("this is testing..");
//		System.out.println("this is testing..");
//	}
	
	@Test
	void test_softassertions()
	{
		System.out.println("this is testing..");
		System.out.println("this is testing..");
		
		SoftAssert sa =new SoftAssert();   //SoftAssert class object
		sa.assertEquals(1, 2);  //soft assertion
		
		System.out.println("this is testing..");
		System.out.println("this is testing..");
		
		sa.assertAll();   //mandatory
		
	}

}
