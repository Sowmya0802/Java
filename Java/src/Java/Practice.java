package Java;

import java.io.FileNotFoundException;

public class Practice {

	public static void main(String[] args) {
		test1();
		Practice jp = new Practice();
		jp.test();
		jp.test3();
	}
	
	private void method1() {
		System.out.println("This is private method 1");
	}
	
	public void encapsulation() {
		method1();
	}
	
	
	public void test3() {
		if(2/2==1) {
		throw new IllegalArgumentException("Throw Exception Sowmya");
		}
	}
	public static void test1() {
		System.out.println("This is static method");
	}
	
	public void test() {
		System.out.println("This is non static method");
	}

}
