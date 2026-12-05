class Acme {
    public static void main(String args[]){
        int n=14;
        int val=2;
        int p=3;
        int number=10;
        for(int i=1;i<=n;i++){
            int temp=number;

            for(int j=1;j<=i;j++){

                if(val==i){
                    System.out.print(temp+" ");
                   
                    if(i==j){
                    val=(val)+p;
                    p++;
                     number+=10;
                    }
                     temp+=10;
                }else{
                    System.out.print("* ");
                }
            }
            System.out.println();
           
        }
    }
}