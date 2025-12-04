class A
{
    public A()
    {
        super();
        System.out.println("in A");
    }
    public A(int n)
    {
        super();
        System.out.println(" int in A");
    }
    
}
class B extends A
{
    public B()
    {
        super();//execute the constructor in super class
        System.out.println("in B");
    }
    public B(int n)
    {
        this();//execute the constructor in same class
        System.out.println(" int in B");
    }
}
public class super1
{
    public static void main(String a[])
    {
        B obj=new B(5);

    }
}