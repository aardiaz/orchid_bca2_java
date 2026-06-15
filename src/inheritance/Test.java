package inheritance;

public class Test {
	
	public static void main(String[] args) {
		
		Programmer  p = new Programmer();
		
		p.id= 3434;
		p.name = "BalMiki";
		p.age = 30;
		p.company = "CG";
		p.salary = 900000;
		p.bonus = 5000;
		p.progLang = "Java";
		p.project = "CMS";
		
		p.print();
		
	}

}
