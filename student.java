class student 
{
    int rollno;//instance variable
    String name;
    static String college;//static variable 
    
    public void show()//non static method
    {
        System.out.println(name + ":" + rollno + ":"+ college);
    }
    static void show1()// static method
    {
        System.out.println("static method");
        System .out .println(college);
        //System.out.println(name + ":" + rollno + ":"+ college); 
        // error in this line because we cannot used non stati variable inside static method
    }
    
    public static void main(String a[])
    {
        student stu1=new student();
        stu1.name="niyati";
        stu1.rollno=9;
        stu1.college="ycce";

        student stu2=new student();
        stu2.name="Vaishnavi";
        stu2.rollno=19;
        stu2.college="ghrce";

        stu1.college="kdk";        
        //static =it is constant for both variable if you change any of them

        stu1.show();
        stu2.show();

        //static variable are used in non static methode.
        student.show1();//static method call with the help of class.

    
    }
}