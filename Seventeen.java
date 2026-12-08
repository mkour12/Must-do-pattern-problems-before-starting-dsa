public class Seventeen{
    public static void main(String [] args){
        int n=5;
        for(int i=1;i<n+1;i++){
            int c=65;
            for(int j=1;j<n-i+1;j++){
                    System.out.print(" ");
                }
            for(int j=1;j<i+1;j++){
                    System.out.print((char)c);
                    c++;
                }
                c--;
            for(int j=1;j<i;j++){
                   c--;
                   System.out.print((char)c);
                }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
    A
   ABA
  ABCBA
 ABCDCBA
ABCDEDCBA                    */