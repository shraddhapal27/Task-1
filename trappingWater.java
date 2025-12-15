public class trappingWater{
public static int TrappedWater(int height[]){

int n = height.length;
// calculate leftmax
int leftmax[] = new int[n];
leftmax[0] = height[0];
for(int i=1; i<n; i++){
leftmax[i] = Math.max(height[i],leftmax[i-1]);
}

// calculate rightmax
int rightmax[] = new int[n];
rightmax[n-1] = height[n-1];
for(int i=n-2; i>=0; i--){
rightmax[i] = Math.max(height[i],rightmax[i+1]);
}          
//loop
int trap_water = 0;
for(int i=0; i<n;i++){
// Waterlevel 
int Waterlevel = Math.min(leftmax[i],rightmax[i]);
 trap_water += Waterlevel-height[i];
}
return trap_water;
}
public static void main(String[] args) {
    int height[] = {4,2,0,6,3,2,5};
    System.out.println(TrappedWater(height));
}
}