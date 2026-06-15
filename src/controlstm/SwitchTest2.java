package controlstm;

public class SwitchTest2 {
	
	public static void main(String[] args) {
		//BUS,BIKE,CAR,VAN
		String vname = "car";
		 int cp = 0;
		 
		 vname = vname.toUpperCase();
		
		 switch(vname) {
		 
		 case  "BUS" :
			     cp = 80;
			     break;
			     
		 case "BIKE" :
			    cp = 2;
			    break;
			    
		 case "CAR" :
			   cp = 4;
			   break;
		 case "VAN" :
			   cp = 8;
			   break;
			   
			   default :
				   System.out.println("invalid input");
		 
		 }
		 
		 System.out.println("Total Capacity = "+cp);
	}

}
