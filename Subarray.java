import java.util.*;
class Subarray{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];

        System.out.println("Enter the Array element:");
        for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
        }
        System.out.println("Enter the Window Size(K):");
        int k=sc.nextInt();
        int maxSum=0;
        for(int i=0;i<n-k;i++){
            int sum=0;
        for(int j=i;j<i+k;j++){
            sum+=arr[j];
        }
        if(sum>maxSum){
            maxSum=sum;
        }
        }
        System.out.println("Maximum sum of array of size"+k+"="+ maxSum);
        }
    }
