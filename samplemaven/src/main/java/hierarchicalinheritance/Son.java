package hierarchicalinheritance;

public class Son extends Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s1 = new Son();
		s1.getName("Dev");
		s1.getAddress("My Address");

	}

	public void getAddress(String address) {
		System.out.println(address);
	}
}
