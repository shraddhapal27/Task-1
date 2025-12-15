public class P1{
public static void selection_sort(int arr[]){

for(int i =0; i<arr.length-1; i++){
int min_ele = i; 
  for(int j = i+1; j<arr.length; j++){
  if(arr[min_ele]>arr[j]){
  min_ele = j;
  }
  }
  //swap
  int temp = arr[min_ele];
  arr[min_ele] = arr[i];
  arr[i] = temp;
}
}

public static void main(String[] args) {
    int arr[] = {3, 6, 2, 1, 8, 7, 4, 5, 3, 1};
    selection_sort(arr);
    for(int i=0 ;i<arr.length; i++){
     System.out.print(arr[i] + " ");
    }
}
}