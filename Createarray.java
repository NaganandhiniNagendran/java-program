
import java.util.*;
class array{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Value:");
        int n=sc.nextInt();
        
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("The values are:");
for(int i=0;i<n;i++){
    System.out.print(arr[i] +" ");

}

    }
}