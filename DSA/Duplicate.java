import java.util.*;

public class Duplicate {
    public static void main(String[] args){
        System.out.println("Enter the Array size:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
         int[] arr=new int[n];
System.out.println("Enter the Array element:");
    
        for(int i=0;i<n;i++){
             arr[i]=sc.nextInt();
        }
        boolean unique=true;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    unique=false;
                    break;
                }
                
            }

        }
        System.out.println(unique);

    }
}
