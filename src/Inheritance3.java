
public class Inheritance3 extends Inheritance4 {

	int a;
	public Inheritance3(int a) {
		super(a);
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
