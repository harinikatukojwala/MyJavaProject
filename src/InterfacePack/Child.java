package InterfacePack;

public class Child implements Interface1 {

	public static void main(String[] args) {
		
		Child C = new Child();
		C.m1();
		C.m2();
		C.m3();

	}

	@Override
	public void m1() {
		
		System.out.println("Hi am m1 method in interface1 implemented in concrete class");
		
	}

	@Override
	public void m2() {
		
		System.out.println("Hi am m2 method in interface2 implemented in concrete class");
		
	}

	@Override
	public void m3() {
		
		System.out.println("Hi am m3 method in interface3 implemented in concrete class");
		
	}

}
