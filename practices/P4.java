public class P4 {
public static int removeDuplicates(int arr[]){
    if(arr.length == 0) return 0 ;
    int i=0; //counter variable
    for(int j=1; j<arr.length; j++){
    if(arr[j] != arr[i]){
       i++;
       arr[i] = arr[j]; 
    }
    }
        return i+1; 
}
  public static void main(String[] args) {
    int arr[] = {1,2,3,4,5,5,6,6,6,7};
    int newLength = removeDuplicates(arr);
    
    for(int i=0; i<newLength; i++)
  {
      System.out.print(arr[i] + " ");
  }
  }
}
