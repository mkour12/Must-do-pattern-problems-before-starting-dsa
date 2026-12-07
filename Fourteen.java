public class Fourteen{
    public static void main(String [] args){
        int n=5;
        for(int i=1;i<n+1;i++){
            for(int j=1, c=65;j<i+1;j++,c++){
                System.out.print((char)c);
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
A
AB
ABC
ABCD
ABCDE                      */