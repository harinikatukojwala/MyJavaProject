package Encapsulation;

public class ATMUser {

	public static void main(String[] args) {
		
		ATMData A = new ATMData();
		A.setname("Arun");
		System.out.println("name of the user: " +A.getname());
		A.setamt(81000);
		System.out.println("salary of user is: "+A.getamt());
		

	}

}
