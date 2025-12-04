//Encapsulation=data and method are combine together into a single unit.
class human
{
    private int age;
    private String name;

    public int getAge()
    {
        return age;
    }
    public void setAge(int a)
    {
        age =a;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String n)
    {
        name =n;
    }
}
public class Encapsulation
{
    public static void main(String a[])
    {
        human obj=new human();
        obj.setAge(30);
        obj.setName("Niyati");

        System.out.println(obj.getName()+" : "+obj.getAge());
    }
}