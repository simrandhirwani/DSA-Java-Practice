import java.util.*;
public class Arrays2d {
    
    public static int countodd(int arr[][]){
        int count =0;
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr[i].length;j++){
                if(arr[i][j]%2 == 0){
                    count++;
                }
            }
        }
        return count;
    }

    //add two matrices of same dimension
    public static void  addmat(int mat1[][],int mat2[][]){
        int mat3[][]= new int [mat1.length][mat1[0].length];
        for(int i = 0;i<mat1.length;i++){
            for(int j = 0;j<mat2[i].length;j++){
                mat3[i][j]=mat1[i][j]+mat2[i][j];
            }
        }
        for(int i = 0;i<mat3.length;i++){
            for(int j = 0;j<mat3[i].length;j++){
                System.out.println(mat3[i][j]+" ");
            }
        }
    }
    //sum of main diagonal of squre matrix
    public static int sumdiag(int mat[][]){
        int sum=0;
        for(int i = 0;i<mat.length;i++){
            for(int j = 0;j<mat[i].length;j++){
                if(i==j){
                    sum+= mat[i][j];
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int matrix[][]=new int[3][3];
        int n = matrix.length, m = matrix[0].length;

        // Scanner sc = new Scanner(System.in);
        // for(int i = 0;i<n;i++){
        //     for(int j = 0;j<m;j++){
        //         matrix[i][j] = sc.nextInt();
        //     }
        // }
        // //output
        // for(int i = 0;i<n;i++){
        //     for(int j = 0;j<m;j++){
        //         System.out.println(matrix[i][j]+" ");
        //     }
        //     System.out.println();
        // }

        int mat1[][]={{1,2,3,4,},
                    {4,5,6,7}};

        int mat2[][]={{8,9,10,11},{12,13,14,15}};

        int mat[][]={{1,1},{1,1}};
        System.out.println(sumdiag(mat));
       // addmat(mat1,mat2);

    }
}
