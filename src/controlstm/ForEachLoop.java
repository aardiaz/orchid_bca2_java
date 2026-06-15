package controlstm;

public class ForEachLoop {
	
	/*
	 * ------------- Enhance for loop/forEach loop ------------
	 *  # use to read data from collection(array,list,set,map etc.)
	 *  # syntax :
	 *  
	 *      for(data_type var_name : collection){
	 *       
	 *          //statements
	 *      
	 *      }
	 */
	
	public static void main(String[] args) {
		
		int values[] =  {34,35,66,78,8,76,54,3,242,5,6,78};
		
		int s = 0;
		for(int x : values) {
			System.out.println(x);
			s += x;
		}
		
		System.out.println("sum = "+s);
	}

}







