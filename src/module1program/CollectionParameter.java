package module1program;
import java.util.ArrayList;
import java.util.Collection;
public class CollectionParameter
{
	 static void  mergeCollectionDemo(Collection<String> c1, Collection<String> c2)
	 {
		 c1.addAll(c2);
	 }
	 public static void main(String[] args)
	 {
		
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("banana");
		a1.add("apple");
		
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Grapes");
		a2.add("Kivi");
		
		System.out.println("Before merge");
		System.out.println("1st List:"+a1);
		System.out.println("2nd List:"+a2);
		
		mergeCollectionDemo(a1,a2);//calling method of aaraylist
		
		 
		System.out.println("After Merge list:\n" +a1);
		
		
	}
}
