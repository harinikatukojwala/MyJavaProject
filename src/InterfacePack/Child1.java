package InterfacePack;

public class Child1 implements Interface2, Interface3, Interface4 {

	public static void main(String[] args) {
		
		Child1 C = new Child1();
		C.m2();
		C.m3();
		C.m4();

	}

	@Override
	public void m4() {
		
		System.out.println("I am m4 method from concrete class");
	}

	@Override
	public void m3() {
		
		System.out.println("I am m3 method from concrete class");
	}

	@Override
	public void m2() {
		
		System.out.println("I am m2 method from concrete class");
	}

}
