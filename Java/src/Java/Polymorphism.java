package Java;

public class Polymorphism extends Practice {

	public static void main(String[] args) {
		Polymorphism ph = new Polymorphism();
		ph.test1();
		ph.encapsulation();
		ph.sowmya(2);
	}
	
	
	
	public void test() {
		System.out.println("This is polymorphism class");
	}
	
	public void sowmya() {
		System.out.println("This is sowmya method");
	}
	
	public void sowmya(String ref) {
		System.out.println("This method accepts string argument "+ ref);
	}
	
	public void sowmya(int i) {
		System.out.println(3 + i);
	}
	
	public void sowmya(String ref, int j) {
		int k = 9+j;
		System.out.println(ref + " " + k);
	}
	
	public void sowmya(int m, String s) {
		
	}

}
