class reverse
{
    public static void main(String a[])
    {
        String update=" ";
        StringBuffer name=new StringBuffer("Niyati");
        for (int i=name.length()-1;i>=0;i--)
        {
            update+=name.charAt(i);
        }
        System.out.println(update);
    }
}