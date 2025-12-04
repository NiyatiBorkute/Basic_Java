class Calc
{
    public int add(int n1,int n2)
    {
        return n1+n2;
    }
    public int sub(int n1,int n2)
    {
        return n1-n2;
    }
}
class AdvCalc extends Calc
{
    public int mul(int n1,int n2)
    {
        return n1*n2;
    }
    public int div(int n1,int n2)
    {
        return n1/n2;
    }
}
public class inheritance
{
    public static void main(String a[])
    {
        AdvCalc obj=new AdvCalc();
        int r1=obj.add(3,4);
        int r2=obj.sub(9,2)
        ;
        int r3=obj.mul(3,4);
        int r4=obj.div(8,2);
        System.out.println(r1 +" "+ r2 +" "+ r3 +" "+ 
        r4);
    }
}
