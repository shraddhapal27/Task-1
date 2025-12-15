public class P2 {
public static void main(String[] args) {
    
    int matrix[][]  = {
                          {1,2,7,8},
                          {3,9,0,7},
                          {4,5,8,1},
                          {7,7,7,7}
                    };
                    int count = 0;
                    for(int i=0; i<matrix.length; i++){
                    for(int j=0; j<matrix[i].length; j++){
                    if(matrix[i][j] == 7){
                    count++;
                    }
                    }
                    }
                    System.out.println("the number of 7's in matrix is :" + count);
}
}