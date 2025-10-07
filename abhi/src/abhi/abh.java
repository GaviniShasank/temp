package abhi;
class abh extends Exception{
	abh(String s)
	
	{
super(s);		
	}
	
}
class demo{
	static void vaild(int age) throws abh{
		if(age<18)
		{
			throw new abh("error");
		}
		else
		{
			System.out.println("valid");
			
		}
	}

	public static void main (String[] args) {
	try {
		vaild(20);
	}
	catch(Exception  e){
		System.out.println("error");
		
	}
	}
}




