import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int temp=1;
        int[][] arr=new int[n][m];
        for(int i=0;i<n;i++){
                if(i%2==0){
                for(int j=0;j<m;j++){
                    System.out.print(temp+" ");
                    temp++;
                }
            }else{
                int start=temp+m-1;
                for(int j=0;j<m;j++){
                    System.out.print(start+" ");
                    start--;
                
                }
                temp+=n;
                
            }
            System.out.println(" ");
                }
            }
        }