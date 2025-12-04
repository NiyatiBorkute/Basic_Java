//Anonymous=It is Simply mean something does'nt have a name.
class job
{
    public void show()
    {
        System.out.println("in show ");
    }
}
public class Anonymous
{
    public static void main (String a[])
    {
        job obj=new job()
        {
            public void show()
            {
                System.out.println("show new");
            }
        };
        obj.show();
    }
}