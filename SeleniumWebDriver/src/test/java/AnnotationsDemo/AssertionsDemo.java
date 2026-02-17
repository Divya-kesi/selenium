package AnnotationsDemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {

	@Test
	void testTitle()
	{
		String exp_title="opencart";
		String act_title="openshop";
		
		if(exp_title.equals(act_title))
		{
			System.out.println("Test passed");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("Test failed");
			Assert.assertTrue(false);
		}
		
//		Assert.assertEquals(exp_title, act_title);
	}
}
