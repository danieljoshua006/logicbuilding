package lc;
import java.util.Scanner;

public class lc01 {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter value of X: ");
	        int x = sc.nextInt();

	        System.out.print("Enter value of Y: ");
	        int y = sc.nextInt();

	        // Swapping using a temporary variable
	        int t;
	        t = y;
	        y = x;
	        x = t;

	        System.out.println("After Swapping");
	        System.out.println("X = " + x);
	        System.out.println("Y = " + y);

	        // Print Register Number
	        System.out.println("URK23CS1289");

	        sc.close();
	    }
	}


