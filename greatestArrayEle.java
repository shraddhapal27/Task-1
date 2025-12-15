public class greatestArrayEle {
public static int Largest(int arr[]){
    int Largest = Integer.MIN_VALUE;
    for(int i=0; i<arr.length; i++){
    if(Largest<arr[i]){
    Largest = arr[i];
    }
    }
    return Largest;
}
    public static void main(String[] args) {
        int arr[] = {34,87,65,22,11}; 
        System.out.println("The largest element in this array is : " + Largest(arr));
    }
}
