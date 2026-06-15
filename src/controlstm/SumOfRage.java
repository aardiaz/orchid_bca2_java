package controlstm;

import java.util.Scanner;

public class SumOfRage {
	
	public static void main(String[] args) {
		
		int start;
		int end;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter start number ");
		start = sc.nextInt();
		
		System.out.println("Enter end number ");
		end = sc.nextInt();
		
		
		int s = 0;
		for(;start <= end; start++) {
			
			s = s + start;
		}
		
		System.out.println("Total = "+s);
		
		
		
	}

}
