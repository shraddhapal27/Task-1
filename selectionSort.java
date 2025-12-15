public class selectionSort{
public static void sort(int arr[]){
// [5,4,1,3,2]
for(int i=0; i<arr.length-1; i++){
int min_ele = i;
    for(int j=i+1; j<arr.length; j++){
    if(arr[min_ele]<arr[j]){
    min_ele = j;
    }
    }
    // swap
    int temp = arr[min_ele];
    arr[min_ele] = arr[i];
    arr[i] = temp;
}
}
public static void main(String[] args) {
  int arr[] = {5,4,1,3,2};
  sort(arr);
  for(int i=0; i<arr.length; i++){
  
  System.out.print(arr[i] + " ");
}
}}