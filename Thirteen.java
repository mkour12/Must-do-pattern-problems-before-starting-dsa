public class Thirteen{
    public static void main(String [] args){
        int n=5;
        int p=1;
        for(int i=1;i<n+1;i++){
            for(int j=1;j<i+1;j++){
                System.out.print(p+" ");
                p++;
            }
            System.out.println();
        }
    }
}
/*  Pattern which is going to be printed:
      1 
      2 3 
      4 5 6 
      7 8 9 10 
      11 12 13 14 15                      */