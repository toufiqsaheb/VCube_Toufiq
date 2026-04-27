package Day1;

public class Crickter {
	//instance
	String crickterName;
	int jerseyNo;
	//static
	static String countryName;
	static int countryID;
	
	
	
	
	
	

	public static void main(String[] args) {
		System.out.println("Obj 1");
		//initialization 
		countryName= "India";
		countryID=21;
		
		// TODO Auto-generated method stub
		//Access static data
		System.out.println("Country Name:"+countryName);
		System.out.println("Country Id:"+countryID);
		 //obj creation
		Crickter msd=new Crickter(); 
		
		//
		msd.crickterName= "Rohit Sharma";
		msd.jerseyNo=27;
		
		//Access Instance Data
		System.out.println("Crickter Name:"+msd.crickterName);
		System.out.println("Jersy No:"+msd.jerseyNo);
		
		
		
		
		
		System.out.println("Obj 2");
		
		// TODO Auto-generated method stub
		//Access static data
		System.out.println("Country Name:"+countryName);
		System.out.println("Country Id:"+countryID);
		 //obj creation
		Crickter virat=new Crickter(); 
		virat.crickterName="Virat Kholi";
		virat.jerseyNo=18;
		
		//
		
		//Access Instance Data
		System.out.println("Crickter Name:"+virat.crickterName);
		System.out.println("Jersy No:"+virat.jerseyNo);


	}

}
