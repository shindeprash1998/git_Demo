package practiseprogram1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckedExceptionDemo 
{

	public static void main(String[] args) 
	{
		try
		{
		FileInputStream fis=new FileInputStream("abc.txt");
		System.out.println("file Opned");
		}
		catch(FileNotFoundException e)
		{
			System.out.println("File not found");
		}
		
		
	}
}
