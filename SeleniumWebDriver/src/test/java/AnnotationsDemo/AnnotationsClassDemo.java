package AnnotationsDemo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
 *  1) Login ----@BeforeClass
	2) Search  ----@Test
	3) Advanced Search  ----@Test
    4) Logout  ----@AfterClass
 */
public class AnnotationsClassDemo {

	@BeforeClass
	void login() {
		System.out.println("This os login...");
	}

	@Test(priority = 1)
	void search() {
		System.out.println("This is search..");
	}

	@Test(priority = 2)
	void advsearch() {
		System.out.println("This is advanced search..");
	}

	@AfterClass
	void logout() {
		System.out.println("This is logout...");
	}
}
