package practiseprogram1;

import java.util.Vector;

public class VectorDemo 
{
	public static void main(String[] args) 
	{
		 Vector<String> v1=new Vector<>();
		 
		 v1.add("Deepak");
		 v1.add("Python");
	     v1.add("C++");
	     System.out.println(" add method vector:"+v1);
	     
	     //addElement
	     v1.addElement("shonali");
	     System.out.println("addElement method vector:"+v1);
	     
	     //size()
	    
	     System.out.println("Size of vector:--> " +v1.size());
	     
	     //capacity
	     System.out.println("Capacity of Vector is:"+v1.capacity());
	     
	     //contains
	     System.out.println("Contaoin the element of deepak: " +v1.contains("Deepak"));
	     
	     //remove
	     System.out.println("remove element from vector:"+v1.remove(2));
	     System.out.println("After removing vector element:"+v1);
		
	}

}
