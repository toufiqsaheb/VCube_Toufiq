package Day1;

public class Test {
	static void method1() {
		Test obj=new Test();
		obj.method3();
		obj.method2();
		System.out.println("Method1 called");
		
		
	}
	void method2(){
		System.out.println("Method2 called");
		
	}
	void method3() {
		System.out.println("Method3 called");
		
	}
	static {
		
		System.out.println("Calling Started");
		method1();
		
		
		System.out.println("Calling Ended");

	}
	
	static void pens() {
		int totalamount=100;
		int eachpen=6;
		float a=0;
		a=100/6;
		System.out.println("Total pens"+a);
		a=100%6;
		System.out.println("amount balance"+a);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pens();
		
	}

}
