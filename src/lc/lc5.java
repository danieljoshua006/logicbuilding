package lc;

public class lc5 {

	    public static void main(String[] args) {

	        int[] array = {10, 25, 5, 2, 35};
	        System.out.println("URK23CS1289");
	        System.out.println("Original Array:");
	        for (int i = 0; i < array.length; i++) {
	            System.out.print(array[i] + " ");
	        }

	        for (int i = 0; i < array.length - 1; i++) {
	            for (int j = 0; j < array.length - 1 - i; j++) {
	                if (array[j] > array[j + 1]) {
	                    int temp = array[j];
	                    array[j] = array[j + 1];
	                    array[j + 1] = temp;
	                }
	            }
	        }

	        System.out.println("\nSorted Array:");
	        

	        for (int i = 0; i < array.length; i++) {
	            System.out.print(array[i] + " ");
	        }
	    }
	}


