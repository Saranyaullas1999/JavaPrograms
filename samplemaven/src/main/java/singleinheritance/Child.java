package singleinheritance;

public class Child extends Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c1 = new Child();
		System.out.println(c1.getName("Saranya"));
		c1.getAge(26);

	}
	
	public void getAge(int age) {
		System.out.println(age);
	}

}
