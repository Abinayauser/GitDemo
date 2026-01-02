	import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JavaBasics2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr2 = {1,2,4,5,6,12,33,28,200};
		
		//2,4,6,12,28,200
		for(int i=0; i<arr2.length;i++)
		{
			if(arr2[i] %2==0)
			{
				System.out.println(arr2[i]);
				break;
			}
			else {
				System.out.println(arr2[i] +"is not multiple of 2");
			}
		}
		//create a object of the class
        List<String> a = new ArrayList<String>();
        a.add("Abinaya");
        a.add("Test");
        a.add("ABHJ");
        a.add("Pranav");
        a.add("Testing");
        a.remove(1);
        System.out.println(a.get(4));
		//Normal loop
		for(int i=0; i<a.size();i++)
		{
			System.out.println(a.get(i));
		}
		//enhanced forloop
		for(String val :a)
		{
			System.out.println(val);
		}
		//item is present in Arraylist or not
		System.out.println(a.contains("Testing"));
		String[] name = {"rahul", "shetty", "selenium"};
		List <String>nameArrayList= Arrays.asList(name);
		nameArrayList.contains("Selenium");
	}

}
