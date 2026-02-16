package Java;

import java.util.Scanner;

public class Number {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number: ");
		int no = scanner.nextInt();
		boolean isPrime = true;
		if(no<=1) {
				isPrime = false;
			}
		else {
			for(int i=2; i<=no/2; i++) {
				if(no%i==0) {
				isPrime = false;
				break;
				}
				
			}
		}	
			if(isPrime) {
				System.out.println(no + " is prime"	);
			}
			else {
				System.out.println(no + " is not prime"	);
			}
			
		// implicit type casting
		int i = 3;
		float a = i;
		System.out.println(a);
			
		// explicit type casting
		float b = 30.09f;
		int c = (int) b;
		String n = "200";
		int k = Integer.parseInt(n);
		
		}
	}


