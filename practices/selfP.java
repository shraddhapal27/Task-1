import java.util.*;

public class selfP {
      public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("enter n");
    //   int n = sc.nextInt();
    //   int arr[] = new int[n];
    //   System.out.println("enter array");
    //   for(int i=0; i<n; i++){
    //   arr[i] = sc.nextInt();
    // }
    // int sum = 0;
    // for(int i=0; i<n; i++){
    //    sum += arr[i];
    //    System.out.print(sum);
    //   }
    
    int []arr  = {1,2,3,4,5};
    int max  = Integer.MIN_VALUE;
   for(int i=0; i<arr.length; i++){
   if(arr[i]>max){
   max = arr[i];
   }
   }
   System.out.println(max);
}
}