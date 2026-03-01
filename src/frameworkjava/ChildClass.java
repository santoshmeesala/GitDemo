package frameworkjava;

import org.testng.annotations.Test;

public class ChildClass extends ParentClass {
	@Test
	public void testRun()
	{
		PS3 san = new PS3(3); // parameterized constructor.
		// int a=3;
		doThis(); // Parent class
		System.out.println(san.increment());
		System.out.println(san.decrement());
		//PS4 san1 = new PS4(3); // we can write like this however instead of this using inheritance concept get the properties of parent class (PS4) in child class(PS3).
		System.out.println(san. multiplyTwo());
		
	}

}
