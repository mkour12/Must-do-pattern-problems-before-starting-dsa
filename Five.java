public class Five{
    public static void main(String [] args){
        int n=5;
        for(int i=n+1;i>1;i--){
            for(int j=i;j>1;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
*****
****
***
**
*                                  */