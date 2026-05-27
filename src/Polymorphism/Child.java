package Polymorphism;

public class Child extends Overriding {
	
	void myname() {
		
		super.myname();		
		System.out.println("Hi my name is hasini am child class");
	}

	public static void main(String[] args) {
		
		Child C = new Child();
		C.myname();

	}

}
