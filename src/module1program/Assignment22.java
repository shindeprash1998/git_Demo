package module1program;

public class Assignment22 
{
    int global=10; //global/Instance variable
    
    final int FINAL_VAR = 100; //final
    
    void add()
    {
    	int local=40;//local
    	  System.out.println("Local Variable: " + local);
          System.out.println("Global Variable: " + global);
          System.out.println("Final Variable: " + FINAL_VAR);
    }
    
    public static void main(String[] args) 
    {
    	Assignment22 a1= new Assignment22();
    	a1.add();
	}
	 
	 

}
