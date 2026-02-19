package module1program;
//super calling statement program
 class CAD
 {
	 CAD(int a,int b)
	 
	 {
		System.out.println("1 st constructor"); 
	 }
 }
  class Bita extends CAD
  {

	  Bita(int a)
	{
		super(34,65);
		System.out.println("2nd constructor"); 
	}
	  
  
 }
  class CA extends Bita
  {
	  CA()
	  {
		  super(45);
		  System.out.println("3 rd con");
	  }
	  public static void main(String[] args)
	  {
		 new CA();
		  
		
	}
  }
 
 
