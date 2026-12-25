
public class largestArrey {
    public static int largestNumber (int arr[]){
        int largestArrey =  arr[0];

       for(int i = 0; i < arr.length; i++){
            if(arr[i] > largestArrey){
                largestArrey =  arr[i];
            }
        }
        return largestArrey;
    }





    public static int largest_number(int number[]){
        int count =0;

        for(int i =0;  i < number.length; i++){
            if(10 < number[i]){

                count++;

            }
        }
        return count;
    }



    public static void Counts_odd_even(int arreynumber[]){
        int countEven =  0;
        int countOdd = 0;

        for(int i=0; i<arreynumber.length; i++){
            if(arreynumber[i]%2 == 0){
                System.out.println("Even");
                countEven++;
            }else{
                System.out.println("Odd");
                countOdd++;
            }


        }
        System.out.println(countEven+ " <=");
        System.out.println(countOdd + " <=");
        
    }


    public static void Count_Positive_Negative(int arr[]){
        int postitive = 0;
        int nagtive = 0;
        int Zero = 0 ;

        for(int i =0; i<arr.length;i++){
            if(arr[i] > 0){
                postitive++;
            }else if (arr[i]< 0){
                nagtive ++;
            }else{
                
                Zero++;
            }

        }
        System.out.println(postitive);
        System.out.println(nagtive);
        System.out.println(Zero);
    }
   public static void main(String[] args){

    int[] arr = {2, -5, 0, 8, -3, 0, 7, -1};
     
    Count_Positive_Negative(arr);
   }

    
}