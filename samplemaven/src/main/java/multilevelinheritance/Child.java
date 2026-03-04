package multilevelinheritance;

public class Child extends Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Child c = new Child();
      c.getName("Daksh");
      c.getAge(28);
	  c.getId(8);	
	}
	public void getId(int id) {
		System.out.println(id);
	}

}
