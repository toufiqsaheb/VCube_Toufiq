package Day1;

public class student {

	byte b;
	short s;
	int a;
	long M;
	float f;
	double d;
	char c;
	boolean boo;

	public static void main(String[] args) {
		student A = new student();
		A.show();

	}

	void show() {
		b = 56;
		System.out.println(b);
		s =(short)85264;
		System.out.println(s);
		a=75628;
		System.out.println(a);
		M=9392111785L;
		System.out.println(M);
		f=108526975.863f;
		System.out.println(f);
		d=108.0;
		System.out.println(d);
		c=50;
		System.out.println(c);
		boo=true;
		if(boo=true) {
			System.out.println("Good Job!!");
		}
		System.out.println(boo);
		
		

	}

}
