class Calculator
{
    public int add(int n1 , int n2)
    {
        return n1+n2;
    }
    public int add(int n1 , int n2, int n3)
    {
        return n1+n2+n3;
    }
    public double add(double n1 , int n2)
    {
        return n1+n2;
    }

}
class Overloading
{
    public static void main(String a[])
    {
        int num1=3;
        int num2=5;
        int num3=2;

        Calculator obj=new Calculator();
        int result=obj.add(num1,num2);
        System.out.println(result);
    }
}
// Method Overloading:Method overloading is allow class to have more than one method with same name but have different parameter.
// based on 1.number of parameter, 2.Type of parameter