public class Twelve{
    public static void main(String [] args){
        int n=5;
        int j;
        for(int i=1;i<n+1;i++){
            for(j=1;j<i+1;j++){
                System.out.print(j);
            }
            for(int k= 2*(n-j+1);k>0;k--){
                System.out.print(" ");
            }
            for(j=j-1;j>0;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
      1        1
      12      21
      123    321
      1234  4321
      1234554321                      */