class CommandLineDemo{
    public static void main (String args[]){
        System.out.println("number of Argument"+args.length);
        if(args.length<=0){
            System.out.println("Error:atleast one argument is required:");
        }
        else{
            for(int i=0;i<args.length;i++){
                System.out.println("Hello"+" "+args[i]);
            }
        }
    }
}