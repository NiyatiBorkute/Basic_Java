class bufferstr
{
    public static void main(String a[])
    {
        StringBuffer name=new StringBuffer("Niyati");
        System.out.println(name);
        name.append("Borkute");
        System.out.println(name);
        name.insert(0,"Mrs");
        System.out.println(name);
        name.deleteCharAt(0);
        System.out.println(name);
        name.deleteCharAt(0);
        System.out.println(name);
        name.deleteCharAt(0);
        System.out.println(name);
        System.out.println(name.length());
        String ab=name.substring(0,6);
        System.out.println(ab);

    }
}