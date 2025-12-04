class A  
{
    public void show()
    {
        System.out.println("in show A");
    }
}
class B extends A 
{
    public void show()
    {
        System.out.println("in show B");
    }
}
class C extends A
{
    public void show()
    {
        System.out.println("in show C");
    }
}
public class Polymorphism
{
    public static void main(String a[])
    {
        A obj=new A();
        obj.show();

        obj=new B();
        obj.show();

        obj=new B();
        obj.show();
    }
}