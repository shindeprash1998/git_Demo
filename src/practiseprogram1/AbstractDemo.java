 
package practiseprogram1;

abstract class Demo22
{
    abstract void start();

    void end()
    {
        System.out.println("this is CM");
    }
    static void stop()
    {
    	System.out.println("static method no need to create object of class");
    }
}

public class AbstractDemo extends Demo22
{
    void start()
    {
        System.out.println("this CM body implemented in sub class");
    }

    public static void main(String[] args)
    {
        AbstractDemo a1 = new AbstractDemo();
        a1.start();   
        a1.end();     
        stop();
    }
}

