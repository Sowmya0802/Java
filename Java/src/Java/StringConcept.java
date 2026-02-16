package Java;

import java.util.Scanner;

public class StringConcept {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter string1: ");
		String str = scanner.nextLine();
//		System.out.println("Enter string2: ");
//		String str1= scanner.nextLine();
		
		//reverse string
//		char ch;
//		String nstr = "";
//		for(int i=0; i<str.length(); i++) {
//			ch = str.charAt(i);
//			nstr = ch + nstr;
//		}
//		
//		if(nstr.equals(str)) {
//			System.out.println(nstr + " is palindrome ");
//		}
//		else {
//			System.out.println(nstr + " is not palindrome ");
//			
//		}
	
//		StringBuilder sb = new StringBuilder(str);
//		sb.append(str1);
//		System.out.println("Appended String is: "+ sb);
//		String rev =sb.reverse().toString();
//		System.out.println("Reversed String is: "+ rev);
//		String newstr = sb.delete(1, 3).toString();
//		System.out.println("String after deletion: "+ newstr);

//		for(int i=0; i<str.length(); i++) {
//			char c= str.charAt(i);
//			String s = String.valueOf(c);
//			if(sb.indexOf(s)==-1){
//				sb.append(c);
//			}
//		}
		
		// vowels, consonants and numbers
//		int vowels = 0, consonants = 0, numbers = 0;
//		str = str.toLowerCase();
//		for(char c:str.toCharArray()) {
//			if(c>='a' && c<='z') {
//			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
//				vowels++;
//			}
//			else {
//				consonants++;
//			}
//		  }
//			else if(c>='0' && c<='9') {
//				numbers++;
//			}
//		}
//		System.out.println("Vowels: "+vowels);
//		System.out.println("Consonants: "+consonants);
//		System.out.println("Numbers: "+numbers);
		
		// reverse words in sentence
		String[] words = str.split(" ");
		String reversedsentence = "";
		for(int i=0; i< words.length; i++)
		{
			reversedsentence = words[i] + " " + reversedsentence ;
		}
		System.out.println("Reversed sentence: " + reversedsentence);
		
		//occurence of character
//		System.out.println("Enter any character: ");
//		char ch = scanner.nextLine().charAt(0);
//		int count = 0;
//		for(int i=0; i<str.length(); i++) {
//			if (str.charAt(i)==ch) {
//				count++;
//			}
//		}	
//		System.out.println("'" + ch + "' occured " + count + " times");
		
		//remove spaces
//		StringBuilder result = new StringBuilder();
//		for(int i=0; i<str.length(); i++) {
//			if(str.charAt(i) != ' ') {
//				result.append(str.charAt(i));
//			}
//		}
//		System.out.println("String without spaces: " + result);
//		
	}
}
