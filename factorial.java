public class factorial {
public static int FactorialN(int n){
int fact = 1;
for(int i=1; i<=n; i++){
fact = fact*i;
}
return fact;
}
   public static void main(String[] args) {
    int factorial = FactorialN(3);
    System.out.println(factorial);
   } 
}
