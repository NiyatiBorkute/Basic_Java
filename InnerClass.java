//class inside class is called as inner class.
class outer
{
    int age;

    public void show()
    {
        System.out.println("outer class ");
    }
    class inner
    {
        public void show1()
        {
            System.out.println("inner class");
        }   
    }

}
public class InnerClass
{
    public static void main(String a[])
    {
        outer obj=new outer();
        obj.show();
        outer.inner obj1=obj.new inner();
        obj1.show1();   
    }
}