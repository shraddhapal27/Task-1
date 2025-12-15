public class kadanes {
public static void kadanesAlgo(int numbers[]){
   int curr_sum = 0, max_sum = Integer.MIN_VALUE;
   for(int i = 0; i<numbers.length; i++){
   curr_sum = curr_sum + numbers[i];
   if(curr_sum <0 ){
   curr_sum = 0;
   max_sum = Math.max(curr_sum, max_sum);
   }
   System.out.println(max_sum);
   }
}
    public static void main(String[] args) {
        int numbers[] = {10,20,30,40,50};
        kadanesAlgo(numbers);
    }
}
