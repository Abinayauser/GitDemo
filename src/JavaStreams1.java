import java.util.ArrayList;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class JavaStreams1 {
        //count no.of names starting with alphabet A in list
	//@Test
	public void regular() {
		
	ArrayList<String> names = new ArrayList<String>();	
	names.add("Abinaya");
	names.add("Pranav");
	names.add("Sri");
	names.add("Automation");
	names.add("Appium");
	
	int count=0;
	
	for(int i=0;i<names.size();i++) {
		String actual =names.get(i);
		if(actual.startsWith("A")) {
			count++;
		}
	}
	System.out.println(count);	
	}
	
	@Test
	public void streamFilter() {
		ArrayList<String> names = new ArrayList<String>();	
		names.add("Abinaya");
		names.add("Pranav");
		names.add("Sri");
		names.add("Automation");
		names.add("Appium");
		
	Long c=	names.stream().filter(s -> s.startsWith("A")).count();
	System.out.println(c);
	
	Stream.of("Abinaya","Pranav","Sri","Automation","Appium");
	}
}
