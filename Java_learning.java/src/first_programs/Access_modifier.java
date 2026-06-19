package first_programs;


class PrivateExample{
	public void method() {
		System.out.println("I'm from package1");

	}

	private void method1() {
		System.out.println("I'm from package2");

	}
	protected void method3(){
		System.out.println("I'm from package3");
	}
}

public class Access_modifier {
	public static void main(String[] args) {
		PrivateExample pe = new PrivateExample();
		pe.method();  /* public example */
//		pe.method1();    private example 
		pe.method3(); /* protected example */

	}
}


