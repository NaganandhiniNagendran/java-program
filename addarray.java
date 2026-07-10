import java.util.*;
class addarray{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Value:");
        int n=sc.nextInt();
        
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("The values are:");
for(int i=0;i<n;i++){
    System.out.print(arr[i] +" ");


}

/// sum,diff
int sum=0;
int diff=0;
for(int i=0;i<n;i++){
    if(i%2!=0){
        sum+=arr[i];
    }
    else{
        diff-=arr[i];
    }
}
    System.out.println();
    System.out.println("sum:"+ sum);
    System.out.println("diff:"+ diff);
    

    // swap
    
    int k=0;
    int j=n-1;
    int temp=0;
    while(k<j){
    
       temp=arr[k];
       arr[k]=arr[j];
       arr[j]=temp;
       k++;
       j--;
    }
    
    System.out.println("Swaping Array:");
    for(int i=0;i<n;i++){
        System.out.print(arr[i] +" ");
        
    }


    //// missing value
    int sum=0;
    for(int i=0;i<=n;i++){
         arr[i]=sc.nextInt();
        sum+=arr[i];

    }
    int total=(n+1)*(n+2)/2;
    int missing=total-sum;
    System.out.println("missing value:"+missing);
}

}
    
