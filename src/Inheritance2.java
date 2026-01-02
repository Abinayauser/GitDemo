import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Inheritance2 extends InheritanceClass {

	
	@Test
	public void testRun() {
		Inheritance3 inheritance3 = new Inheritance3(3);
		int a=3;
		doThis();//parent class
		System.out.println(inheritance3.increment());
		System.out.println(inheritance3.decrement());
		
		System.out.println(inheritance3.multiplyThree());

	}
}
