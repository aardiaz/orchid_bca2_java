package controlstm;

public class SwitchTrsyt {
	
	  public static void main(String[] args) {
		
		  int day = 1;
		  
		  String result = null;
		  
		  switch(day) {
		  
		  case 1 :
			    result = "Sunday";
			    //System.out.println("Sunday");
			  break;
			  
		  case 2 :
			  
			  result = "Monday";
			  //System.out.println("Monday");
			  break;
			  
		  case 3 :
			  result = "Tuesday";
			  //System.out.println("Tuesday");
			  break;
			  
		  case 4 :
			  System.out.println("Wednesday");
			  break;
			  
		  case 5 :
			  System.out.println("Thursday");
			  break;
			  
		  case 6 :
			  System.out.println("Friday");
			  break;
			  
		  case 7 :
			  System.out.println("Saturday");
			  break;
			  
			  default :
				  System.out.println("invalid input");
		  
		  }
		  
		  System.out.println("Today is = " + result);
		  
		  
	}

}
