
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
   public static void main(String[] args){

    int arrey[] =  {2,3,4,57,8,9,0};
     
     System.out.print(largestNumber(arrey));
   }

    
}