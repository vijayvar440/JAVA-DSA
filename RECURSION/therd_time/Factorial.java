

public class Factorial {

   public static int findefActorial(int n){
    if(n == 0 ){
        return 1;
         }
    return n*findefActorial(n-1);
   }






 public static void Decresing(int number){
    if(number ==  1){
        System.out.println(number);
        return;
    }

    
    System.out.print(number+ " ");
    Decresing(number-1);


    
 }

 public static void Increessing(int n){
    if (n == 0) {
    return;
}
    Increessing(n-1)   ;
    System.out.println(n);

     

 }


    public static void main(String[] args) {
        int n = 15;
        Increessing(n);

        
    }
}
