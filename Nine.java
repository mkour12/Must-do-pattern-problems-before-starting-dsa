public class Nine{
    public static void main(String [] args){
        int n=5;
        for(int i=1;i<n+1;i++){
            for(int k=1;k<n-i+1;k++){
                System.out.print(" ");
            }
            for(int j=1;j<2*i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-1;i>0;i--){
            for(int k=1;k<n-i+1;k++){
                System.out.print(" ");
            }
            for(int j=1;j<2*i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
    *
   ***
  *****
 *******
*********
 *******
  *****
   ***
    *                              */