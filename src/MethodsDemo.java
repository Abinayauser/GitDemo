
public class MethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       MethodsDemo d = new MethodsDemo();
      // d.getData();
       String name =d.getData();
       System.out.println(name);
       MethodsDemo2 d1 = new MethodsDemo2();
       d1.getUserData();
       getData2();
	}
	public String getData() {
		System.out.println("hello world");
		System.out.println("hello world1");
		System.out.println("hello world2");
		return "rahul shetty";
		
	}
	public static String getData2() {
		System.out.println("hello world");
		System.out.println("hello world12");
		System.out.println("hello world23");
		return "rahul shetty";
	}

}
