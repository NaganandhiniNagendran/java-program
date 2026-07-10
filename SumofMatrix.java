import java.util.*;
public class G {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter the number of column:");
        int col=sc.nextInt();

        int[][] matrix=new int[rows][col];

        System.out.println("enter matrix element:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                matrix[i][j]=sc.nextInt();
            }
        }

        System.out.println("Column sums:");
        for(int j=0;j<col;j++){
int sum=0;
for(int i=0;i<rows;i++){
    sum+=matrix[i][j];
}
System.out.println(sum);
        }
    }
}
