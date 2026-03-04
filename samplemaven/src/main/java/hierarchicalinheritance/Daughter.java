package hierarchicalinheritance;

public class Daughter extends Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Daughter d1 = new Daughter();
		d1.getName("Devika");
		d1.getAge(25);

	}
	public void getAge(int age) {
		System.out.println(age);
	}

}
