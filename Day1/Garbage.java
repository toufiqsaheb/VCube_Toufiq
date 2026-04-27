package Day1;

public class Garbage {
	static void taher() {
		System.out.println("Started");
		
		
	}
	static void outofscope() {
		Garbage g3=new Garbage();
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		taher();
		
		Garbage g=new Garbage();
		g=null;
		
		Garbage g1=new Garbage();
		Garbage g2=new Garbage();
		g1=g2;
		
		
		outofscope();
		
		
		
		new Garbage();
		
		
		
		System.gc();
		System.out.println("Ended");
		

	}

}
