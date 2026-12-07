public class Fifteen{
    public static void main(String [] args){
        int n=5;
        for(int i=1;i<n+1;i++){
            for(int j=(n-i+1), c=65;j>0;j--,c++){
                System.out.print((char)c);
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
ABCDE
ABCD
ABC
AB
A                      */