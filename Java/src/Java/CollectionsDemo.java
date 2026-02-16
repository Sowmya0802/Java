package Java;

import java.util.Collections;
import java.util.HashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class CollectionsDemo {

	public static void main(String[] args) {
		// list
//		Scanner sc = new Scanner(System.in);
//		List<String> list1 = new ArrayList<>();
//		List<Integer> list2 = new ArrayList<>();
//		List<Integer> newlist = new ArrayList<>();
//		System.out.println("Enter size of arraylist1: ");
//		int n1 = sc.nextInt();
//		System.out.println("Enter "+n1+ " numbers in arraylist: ");
//		for (int i=0; i<n1; i++) {
//			String str = sc.nextLine();
//			list1.add(str);
//		}
//		
//		
//		System.out.println("Enter size of arraylist2: ");
//		int n2 = sc.nextInt();
//		System.out.println("Enter "+n2+ " numbers in arraylist: ");
//		for (int j=0; j<n2; j++) {
//			int num2 = sc.nextInt();
//			list2.add(num2);
//		}
//		
//		System.out.println("Arraylist: "+ list1);
//		System.out.println("Arraylist: "+ list2);
//		
//		for(int i=0; i<list1.size(); i++) {
//			for(int j=i+1; j<list1.size(); j++) {
//				if(list1.get(i)==list1.get(j)) {
//					list1.remove(i);
//				}
//			}
//		}
//		System.out.println("Arraylist without duplicates: "+ list1 );
//		
//		for(int a:list2) {
//			if(list1.contains(a)) {
//				newlist.add(a);
//			}
//		}
//		System.out.println("common Arraylist: "+ newlist);
		
		
		// set
//		Set<String> set = new LinkedHashSet<>(list1);
//		List<String> listnew = new ArrayList<>(set);
//		System.out.println("Arraylist without duplicates: "+ listnew );
//		System.out.println("Enter a number to search: ");
//		int k = sc.nextInt();
//		System.out.println("the number " +k+ " is in the set: " +set.contains(k));
		
		
		// queue
		 Queue<Integer> queue = new PriorityQueue<>();

	        queue.add(1);       
	        queue.offer(2);     
	        queue.offer(3);

	        System.out.println("Queue: " + queue); 

//	        System.out.println("Peek: " + queue.peek()); 
	        System.out.println("Remove: " + queue.remove(2));
//	        System.out.println("Poll: " + queue.poll());     
//	        System.out.println("Queue after removals: " + queue); 
	        
	    // map
//	    Map<Integer, String> map = new HashMap<>();
//	    map.put(1, "Mango");
//	    map.put(2, "Apple");
//	    map.put(3, "Banana");
//	    map.put(4, "Watermelon");
//	    map.remove(4);
//	    System.out.println(map);
		
		// collections utility class
//		System.out.println("Arraylist: "+ list1 );
//		Collections.sort(list1);
//		System.out.println("Sorted Arraylist: "+ list1 );
//		int index = Collections.binarySearch(list1, 60);
//		System.out.println("Index of 60 is "+index);
//		
//		Collections.shuffle(list1, new Random(3));;
//		System.out.println("Shuffled list:"+list1);
	
	}

}
