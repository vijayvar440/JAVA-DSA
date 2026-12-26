

public class Factorial {

   public static int findefActorial(int n){
    if(n ==0 ){
        return 1;
         }
    return n*findefActorial(n-1);
   }



    public static void main(String[] args) {
        int n= 5;
        System.out.println(findefActorial(n));

        
    }
}
