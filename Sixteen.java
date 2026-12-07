public class Sixteen{
    public static void main(String [] args){
        int n=5;
        int c=65;
        for(int i=1;i<n+1;i++){
            for(int j=1;j<i+1;j++){
                System.out.print((char)c);
            }
            System.out.println();
            c++;
        }
    }
}
/*  Pattern which is going to be printed:
A
BB
CCC
DDDD
EEEEE                      */