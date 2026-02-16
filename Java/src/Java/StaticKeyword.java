package Java;

public class StaticKeyword {
	
	 static int a = 10;
	
	public static void main(String[] args) {
		StaticKeyword st = new StaticKeyword();
		StaticKeyword st1 = new StaticKeyword();
		int a = 12;
		st.a = 13;
		st1.a = 14;
		System.out.println(st.a);
		System.out.println(st1.a);
	}
}
