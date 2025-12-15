package Questions;
import java.util.Scanner;


public class LinearSearch {
 
 public static int Searching(int num[], int key){
    for(int i=0; i<num.length; i++){
    if(num[i] == key){
      return i;
    }
}
    return -1;
 }

  public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numbers = new int[n];
        int key = 15;
        for(int i=0; i<numbers.length; i++){
        numbers[i] = sc.nextInt();
        }
         int result =   Searching(numbers,key);
       if(result == -1){
       System.out.println("element not found");
       }else{
         System.out.println("key is at index "+ result);
       }
  }  
}
