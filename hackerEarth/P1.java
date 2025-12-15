package hackerEarth;
import java.util.*;

public class P1 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // ArrayList<Integer> list = new ArrayList<>();
        
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.remove("Mango");
     
     for(String fruit : fruits){
        System.out.println(fruit);
     }
    }
}
// what is the basic difference between semaphore(OS) synchronize(OS) lock(DBMS);