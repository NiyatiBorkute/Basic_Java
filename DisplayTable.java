class DisplayTable{
    public static void Table(int n){
        for(int i=1;i<=10;i++){
            System.out.println(n +"*"+i+"="+(n*i));
        }
    }


public static void main(String args[] ){
    System.out.println("enter Argument"+args.length);
    if(args.length<=0){
        System.out.println("Error:atleast one argument required");
    }
    else{
        Table(Integer.parseInt(args[0]));
    }
}
}