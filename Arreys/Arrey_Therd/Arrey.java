
public class Arrey{

    // public static  int LinerSerch(int number[],int key){

    //     for(int i =0; i<number.length; i++){
    //         if(number[i] == key){
    //             return i;
    //         }
    //     }

    //     return -1;

         



    // }

    public static  int LinerSerch(int number[]){

        int largest = Integer.MIN_VALUE;

        for(int i =0; i<number.length; i ++){
            if(largest<number[i]){
                largest =  number[i];
            }
        }
        return largest;

    }
    public static void main(String args[]){
        int number[]  =  {2,3,4,5,6,7,8,9};
        int key  = 4;
        

        int index =  LinerSerch(number);
        if(index == -1){
            System.out.println("NPT FOUND");
        }else{
            System.out.println("Bigest number is  = "+ index);
        }
    }
}