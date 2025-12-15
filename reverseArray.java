
import java.util.Scanner;
public class reverseArray {

 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int size = sc.nextInt();
 int numbers[] = new int[size];
 for(int i=0; i<numbers.length; i++){
   numbers[i] = sc.nextInt();
 }
    int first=0; int last = numbers.length-1;
    while (first<last) {
        int temp = numbers[last];
        numbers[last] = numbers[first];
        numbers[first] = temp;
        first++;
        last--;
    }
    System.out.println("reversed arrray");
    for(int reversed:numbers){
    System.out.println(reversed);
    }
 }   
}
