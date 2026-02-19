package module1program;

public class AccessSpecifier
{

    // Public method
    public void publicMethod() {
        System.out.println("This is Public Method");
    }

    // Protected method
    protected void protectedMethod() {
        System.out.println("This is Protected Method");
    }

    // Default method (no access specifier)
    void defaultMethod() {
        System.out.println("This is Default Method");
    }
    private void privatemethod()
    {
    	System.out.println("this is private");
    }
    public static void main(String[] args) 
    {
    	
    	AccessSpecifier a1=new AccessSpecifier();
    	a1.publicMethod();
    	a1.protectedMethod();
    	a1.defaultMethod();
    	a1.privatemethod();
    	}
}
