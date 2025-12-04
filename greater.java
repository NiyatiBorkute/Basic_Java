class greater
{
    public static void main(String a[])
    {
        int x=5;
        int y=20;
        int z=2;
        
        if(x>y && x>z)
            System.out.println(x);
        else if(y>x && y>z)
            System.out.println(y);
        else
            System.out.println(z);

        //turnery operation
        int c=2;
        int d=6;
        int result=(c>d?c:d);
        System.out.println(result);
    }
}