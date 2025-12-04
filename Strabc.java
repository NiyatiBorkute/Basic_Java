class strabc
{
    public static void main(String a[])
    {
        String name="Niyati";
        String last="Borkute";
        //String name=new String("niyati");
        //In java String is not primative data type it is class.
        System.out.println(name.concat("Borkute"));
        System.out.println(name+" "+last);
        System.out.println(name);
        name=name+last;
        System.out.println(name);
      

        char fc=name.charAt(0);
        System.out.println(fc);
    }
}