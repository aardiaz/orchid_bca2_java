package controlstm;

public class NestedTest {
	
	public static void main(String[] args) {
		
		String citizen ="indian";
		int age = 20;
		boolean hvVoterId = true;
		
		if(citizen.equalsIgnoreCase("nepali")) {
			
			 if(age >=18) {
				 
				 if(hvVoterId) {
					 System.out.println("You can vote");
				 }else {
					 System.out.println("invalid voter id");
				 }
				
			 }else {
				 System.out.println("You are under age !!");
			 }
			
		}else {
			System.out.println("invalid citizenship");
		}
		
		
		
	}

}
