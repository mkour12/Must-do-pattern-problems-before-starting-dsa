public class TwentyTwo{
    static void pattern(int n){
        for(int i=0;i<2*n-1;i++){
            for(int j=0;j<2*n-1;j++){
                int left=j;
                int right=(2*n-2)-j;
                int top=i;
                int down=(2*n-2)-i;
                System.out.print(n-(Math.min(Math.min(left,right),Math.min(top,down))));
            }   
            System.out.println();
        }
        } 
    public static void main(String [] args){ 
        int n=5;
        pattern(n);  
    }
}
/*  Pattern which is going to be printed:

555555555
544444445
543333345
543222345
543212345
543222345
543333345
544444445
555555555

                   */