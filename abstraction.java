//abstraction : abstractin is hiding implementatin details and  showing only essential information
 abstract class Car
 {
    public void playmusic()
    {
        System.out.println("Playing music");
    }
    public abstract void drive();
 }
 class wagonR extends Car
 {
   public void drive()
   {
      System.out.println("driving");
   }
 }
 public class abstraction
 {
    public static void main(String a[])
    {
         wagonR obj=new wagonR();
         obj.playmusic();
         obj.drive();
    }
 }