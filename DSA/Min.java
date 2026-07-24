import java.util.*;
class Min{
    public static void main(String[] args){
        System.out.println("Enter the number:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        // int sum=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            // sum+=arr[i];
        
        // if(arr[i]==0){
        //     System.out.print(arr[i]);
        }

    
        for(int i=0;i<n;i++){

        if(i%2==0){
System.out.print(arr[i]+" ");
        }

    }

}
}