package Java;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Array {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        for (int i = 0; i < n; i++)
        {
        	System.out.print(arr[i]+" ");
        }
        
        
        //largest and smallest number 
//		int smallest = arr[0];
//		int largest = arr[0];
//		for(int i=0; i<arr.length; i++ ) {
//			if (arr[i]<smallest) {
//				smallest = arr[i];
//			}
//			if (arr[i]>largest) {
//				largest = arr[i];
//			}
//		}
//		System.out.println("Smallest number is: " + smallest);
//		System.out.println("Largest number is: " + largest);
        
        //duplicate numbers
//        System.out.println("Duplicate numbers: ");
//        for (int i=0; i<arr.length; i++) {
//        	for (int j=i+1; j<arr.length; j++) {
//        		if(arr[i]==arr[j]) {
//        			System.out.print(arr[i]+ " ");
//        			break;	
//        		}
//        	}
//        }
//        Set<Integer> set = new LinkedHashSet<Integer>();
//        for(int i:arr)
//        {
//        	set.add(i);
//        }
//        System.out.println("\nArray without duplicate numbers is: "+set);
        
		
        //sort
        Arrays.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));

        //reverse array
//        for (int i = 0; i < arr.length / 2; i++) {
//        	int temp = arr[i];
//        	arr[i] = arr[arr.length - 1 - i];
//        	arr[arr.length - 1 - i] = temp;
//        }
	
//        System.out.println("Reversed array: " + Arrays.toString(arr));
        
        //sum of array elements
//        int sum = 0;
//        for(int num:arr) {
//        	sum = sum+num;
//        }
//        System.out.println("Sum:" + sum);
//		
	}
	
}


