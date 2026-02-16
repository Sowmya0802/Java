package Java;

public class ArraySort {

	public static void main(String[] args) {
		
		int arr[] = {45, 32, 15, 65, 28};
		int n = arr.length;
		
		// bubble sort
//		for (int i = 0; i < n - 1; i++) {
//	        for (int j = 0; j < n - 1 - i; j++) {
//	            if (arr[j] > arr[j + 1]) {
//	                int temp = arr[j];
//	                arr[j] = arr[j + 1];
//	                arr[j + 1] = temp;
//	            }
//	        }
//		} 
//		System.out.println("Sorted array:");
//		for (int num:arr) {
//			System.out.print(num + " ");
//		}
		
		// selection sort
		for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
		System.out.println("Sorted array:");
		for (int num:arr) {
			System.out.print(num + " ");
		}
		
		// insertion sort
		for (int i = 1; i < n; i++) {
	        int key = arr[i];
	        int j = i - 1;

	        while (j >= 0 && arr[j] > key) {
	            arr[j + 1] = arr[j];
	            j--;
	        }
	        arr[j + 1] = key;
	    }

	}

}
