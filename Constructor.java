class human
{
    private int age;
    private String name;

    public human()//default Constructor
    {
        System.out.println("this is contructor");
    }
    public human(int age,String name)//parameteries costructor
    {
        this.age=age;
        this.name=name;
    }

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
public class Constructor
{
    public static void main(String a[])
    {
        human obj=new human(21,"Niyati");
        // obj.setAge(30);
        // obj.setName("Niyati");

        System.out.println(obj.getName()+" : "+obj.getAge());
    }
}