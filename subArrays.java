public class subArrays {
public static void sub(int numbers[]){
// [1,2,3,4]
for(int i=0; i<numbers.length; i++){
for(int j=i; j<numbers.length; j++){
for(int k=i; k<=j; k++){
System.out.print(numbers[k]+ " ");
}
System.out.println();
}
System.out.println();
}

}
    public static void main(String[] args) {
        int arr[] = {1,2,3,4};
        sub(arr);
        
    }
}
