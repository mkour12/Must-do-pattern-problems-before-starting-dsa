public class Three{
    public static void main(String [] args){
        int n=5;
        for(int i=1;i<n+1;i++){
            for(int j=1;j<i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
/*                          Pattern which is going to be printed :
                            1
                            12
                            123
                            1234
                            12345                                             */