class hello
{
    public static void main(String a[])
    {
        System.out.println("hello world");
        int num1=1;
        int num2=2;
        int result=num1+num2;
        System.out.println(result);

        // Type Casting:explicit conertion is called type casting
        //1. float to int 
        float ad = 5.6f;
        int b=(int)ad;
        System.out.println(b);

        //2.int to byte
        int f =125;
        byte e = (byte)f;
        System.out.println(e);

        //Type Promotion:Automatically promoted into int because byte is range upto 127
        byte x=10;
        byte y=20;
        int ans=x*y;
        System.out.println(ans);
    }

}