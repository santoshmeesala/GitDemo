package frameworkjava;

public class PS3 extends PS4 {
	int a;
	public PS3(int a)
	{
		super(a); // Parent class constructor is invoked. When inheritance is required we use super() keyword. Super() keyword must be place first line of child constructor.
		this.a=a;
	}
		public int increment() {
		a=a+1;
		return a;
	}
	
	public int decrement() {
		a=a-1;
		return a;
	}

}
