public class BinarySearch{
public static int Search(int numbers[],int key){
   int start = 0,end = numbers.length-1;
   int mid = (start + end)/2;
   while(start <= end){
   if(numbers[mid] == key){
   return mid;
   }else if(numbers[mid] < key){
   start = mid +1;
   }else{
   start = mid-1;
   }
   }
   return -1;
}
public static void main(String[] args) {
    int numbers[] = {10,20,30,40,50,60};
    int key = 30;
    System.out.println("the key is at index: " + Search(numbers,key));
}
}