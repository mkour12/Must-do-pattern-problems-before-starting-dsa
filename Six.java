public class Six{
    public static void main(String [] args){
        int n=5;
        for(int i=n+1;i>1;i--){
            for(int j=1;j<i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
12345
1234
123
12
1                                  */