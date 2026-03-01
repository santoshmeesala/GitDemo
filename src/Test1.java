 // Count the number of names Starting with Alphabet A in  list.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {

	//@Test
	public void regular()
	{
		ArrayList<String> names = new ArrayList<String>();
		names.add("Aruna");
		names.add("Santosh");
		names.add("Avinash");
		names.add("Kumar");
		names.add("Arvind");
		int count=0;
		for(int i=0;i<names.size();i++ )
		{
			String actual = names.get(i);
			if (actual.startsWith("A"))
			{
				count++;
			}
		}
		
		System.out.println(count);
	}
	
	//@Test
	public void StreamFilter()
	{
		ArrayList<String> names= new ArrayList<String>();
		names.add("Aruna");
		names.add("Santosh");
		names.add("Avinash");
		names.add("Kumar");
		names.add("Arvind");
		// There is no life for intermediate operation if there is no terminal operation.
		// Terminal operation will execute only if intermediate operation(filter) returns true.
		// We can create Stream.
		// How to use filter in Stream API.
		long c = names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
		
		long d= Stream.of("Aruna","Santosh","Avinash","Kumar","Arvind").filter(s->   // Here right side expression of (->) lamda symbol wants to write other line we can write like this.
		{
			s.startsWith("A");
			return true;
		}).count();
		System.out.println(d);
		
		// Print the names whose length is >4 
		//names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
		
		}
	
	//@Test
	public void streamMap()
	{
		ArrayList<String> names1 = new ArrayList<String>();
		names1.add("men");
		names1.add("women");
		names1.add("man");
		
		// Print names which have last letter as "a" with uppercase.
		Stream.of("Aruna","Santosh","Avinash","Kuma","Arvind").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		// Print names which have first letter as "A" with uppercase and sorted.
		String[] arr = {"Aruna","Santosh","Avinash","Kuma","Arvind"};
		List<String> names = Arrays.asList(arr);
		names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		// Merging two different lists
		Stream<String>newStream = Stream.concat(names1.stream(), names.stream());
		//newStream.sorted().forEach(s->System.out.println(s));
	    // Verify "adam" is present or nor in the stream. 
		boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("kuma"));
		System.out.println(flag);
		Assert.assertTrue(flag);
	}
	
	@Test
	public void streamCollect()
	{
		
	List<String>is = Stream.of("Aruna","Santosh","Avinash","Kuma","Arvind").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).collect(Collectors.toList()); // map() is used to modify the stream.
	System.out.println(is.get(0));
	
	List<Integer>numbers = Arrays.asList(3,2,2,7,5,1,9,7);
	// Print unique number from this array.
	// sort the array - 3rd index - 1,2,3,5,7,9
	//numbers.stream().distinct().forEach(s->System.out.println(s));
	List<Integer> sa = numbers.stream().distinct().sorted().collect(Collectors.toList());
	System.out.println(sa.get(2));
	}
	

}
