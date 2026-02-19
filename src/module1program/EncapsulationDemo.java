package module1program;

class Student
{
	private int id;
	private String name;
	
	public void SetId(int id)
	{
		this.id=id;
	}
	public void SetName(String name)
	{
		this.name=name;
	}
	
	public int getId()
	{
		return id;
	}
	
	public String getName()
	{
		return name;
	}
}
public class EncapsulationDemo 
{
	public static void main(String[] args) 
	{
		Student s1=new Student();
		s1.SetId(123);
		
		s1.SetName("Prashant");
		System.out.println("Student id:" +s1.getId());
		System.out.println("Student name:" +s1.getName());
	}

}
