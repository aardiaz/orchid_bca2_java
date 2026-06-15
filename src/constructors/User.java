package constructors;

import javax.swing.JOptionPane;

public class User {
	
	//instance variables
	String username;
	String password;
	
	//-------------- default constructor ---------------
	
	User(){
		username = "admin";
		password = "1234";
	}
	
	
	User(String password){
		this.password = password;
	}
	
//---------------- parameterized  Constructor ---------------
	 User(String username, String password){
		 
		  // this();
		  // this("sdfs","334");
		 
		    this.username  = username;
		    this.password = password;
		    
		    //this.printUser();
		    
		    /*
		     * 'this' keyword represents current object.
		     * 
		     * # we can use this keyword as :
		     *   a. to call instance variables.
		     *   b. to call instance methods
		     *   c. to call constructors
		     * 
		     */
	  }
	
	//instance method
	void printUser() {
		System.out.println("UserName = "+username);
		System.out.println("Password = "+password);
	}

	public static void main(String[] args) {
		 
		User u1= new User("Hari", "999");
		u1.printUser();
	}
}
