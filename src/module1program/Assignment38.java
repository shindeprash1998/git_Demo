package module1program;

public class Assignment38 
{
	public static void main(String[] args) 
	{
		 
				double [] array=new double[4];
				array[0]=10;
				array[1]=45;
				array[2]=30;
				array[3]=40;
				double sum=0;
				double avg=0;
				
				for(int i=0;i<array.length;i++)
				{
					sum=sum+array[i];
					 
				}
				avg=sum/array.length;
				System.out.println("Average of values present-> "+avg);
				
				
				
			}
}