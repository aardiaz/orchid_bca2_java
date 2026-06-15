package controlstm;

import java.util.Scanner;

public class IfTest {
	
	/*  # syntax :
	 * 
	 *   if(condition){
	 *   
	 *       //statements
	 *   }
	 */
	
	public static void main(String[] args) {
		
		int salary;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your salary ");
		salary = sc.nextInt();
		
		if(salary < 50000) {
		    salary = salary + 5000;
		}
		
		System.out.println("Salary = "+salary);
		
	}
	
	

}
