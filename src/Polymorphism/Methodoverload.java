package Polymorphism;

public class Methodoverload {
	
	void myname() {
		
		System.out.println("Hi my name is Harini");
	}

	public static void main(String[] args) {
		
		Methodoverload M = new Methodoverload();
		M.myname();
		M.myname(36);
		M.myname("Arun");
		M.myname("Nihaan", 8);

	}
	
	void myname(int a) {
		
		System.out.println("My age is: " +a);
	}
	
	void myname(String k) {
		
		System.out.println("My husband name is: " +k);
	}
	
	void myname(String n, int h) {
		
		System.out.println("My son name is: " +n + " & " + "his age is: " +h);
	}

}
