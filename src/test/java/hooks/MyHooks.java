package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;

public class MyHooks {
	
	@Before("@regression")
	public void beforeHooks1()
	{
		System.out.println("Before hook1 is running");
	}
	
//	@Before(order = 2)
//	public void beforeHooks2()
//	{
//		System.out.println("Before hook2 is running");
//	}
	
	
	@After("@sanity")
	public void afterHook1()
	{
		System.out.println("After hook1 is running");
	}
	
//	@After(order = 0)
//	public void afterHook2()
//	{
//		System.out.println("After hook2 is running");
//	}
	
	@BeforeStep
	public void beforeStep()
	{
		System.out.println("Before step is executing");
	}
	
	@AfterStep
	public void afterStep()
	{
		System.out.println("After step is executing");
	}
	
	
	@BeforeAll
	public static void beforeAll()
	{
		System.out.println("Before all is executing");
	}
	
	@AfterAll
	public static void afterAll()
	{
		System.out.println("After all is executing");
	}
	
	
	
	

}
