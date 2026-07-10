import java.util.*;
public class Twodarray{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        //Array1
        System.out.println("Enter the rows 1:");
        int n=sc.nextInt();
        System.out.println("Enter the column 1:");
        int m=sc.nextInt();
        int [][] arr=new int[n][m];

        ///Array2
         System.out.println("Enter the rows 2:");
        int n1=sc.nextInt();
        System.out.println("Enter the column 2:");
        int m1=sc.nextInt();
        int [][] arr1=new int[n1][m1];
// System.out.println("Rows:"+arr.length);
// System.out.println("Column:"+arr[0].length);
      /// array 1 input
System.out.println("Array-1");
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    arr[i][j]=sc.nextInt();
                }
            }

            /// array-2 input
            System.out.println("Array-2:");
            
            for(int i=0;i<n1;i++){
                for(int j=0;j<m1;j++){
                    arr1[i][j]=sc.nextInt();
                    }
            }

            //Add
                    if(n==n1&&m==m1){
                    
                    int[][] add=new int[n][m];
                    for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                add[i][j]= arr[i][j]+arr1[i][j];
                }
            }
              
              //print
             System.out.println("Addition:");
             for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(add[i][j]+" ");
                }
                System.out.println();
             }

             //Diff
int[][] diff=new int[n][m];
                    for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                diff[i][j]= arr1[i][j]-arr[i][j];
                }
            }
              
              //print
             System.out.println("Sub:");
             for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(diff[i][j]+" ");
                }
                System.out.println();
             }

             // mull
             int[][] mul=new int[n][m];
                    for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    for(int k=0;k<m;k++){
                mul[i][j]+= arr[i][k]*arr1[k][j];
                }
            }
                    }
              
              //print
             System.out.println("mul:");
             for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                  System.out.print(mul[i][j]+" ");
                }
                System.out.println();
             }
                   
            }
    }
        }
    
    /// Two array

