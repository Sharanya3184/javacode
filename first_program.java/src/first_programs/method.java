package first_programs;

//public class method {
//	int example() {
//		int a = 5;
//		return a;
//	}
//
//	public static void main(String[] args) {
//		method m = new method();
//	System.out.println(m.example());
//			
//	}
//}
//--------------------------------------


public class method {
	
	
	void addition()/* method without argument*/ {
		int a=10;
		int b=20;
		float c=a+b;
		System.out.println("Result: "+c);
	}
	
	void sub(int a, int b) /*method with argument*/ {
		float c=a-b;
		System.out.println("Result: "+c);
		
	}
	
	void mul(int a, float b) {  /* method for don't return*/
		double c=a*b;
		System.out.println("Result: "+c);
	}
	
	void str(String a, String b, String c) {
		System.out.println("Result: "+ a+b+c);
	}
	
	public static void main(String[]args) {
		method m= new method();
		m.addition();
		m.sub(20, 4);
		m.mul(20, 2);
		m.str("10 ","20 ","30 ");
		
		
		
	}
}



