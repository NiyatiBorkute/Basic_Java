class Sum{
    public static void main(String [] args){
        System.out.println("enter argument :"+args.length);
        if(args.length<=0){
            System.out.println("Error:atleast one parameter is required:");
        
        }
        else{
            int sum=0;
            for(int i=0;i<args.length;i++){
                sum=sum+Integer.parseInt(args[i]);
            
            }
            System.out.println("sum is" + sum);
        }
    }
}