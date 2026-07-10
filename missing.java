import java.util.*;
public class missing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();

        } for(int i=0;i<n;i++){
            arr2[i]=sc.nextInt();
            
        }
        for(int i=0;i<n;i++){
            int count=0;
            int count1=0;
            for(int j=0;j<n;j++){
            if(arr1[i]==arr2[j]){
                // System.out.print(arr1[i]+" ");
                count++;}
            
            // }else if(arr1[i]!=arr2[j]){
            //     System.out.print(arr2[j]);
            // }
    }
    if(count==0){
        System.out.print(arr1[i]+" ");
    }
    for(int j=0;j<n;j++){
            if(arr2[i]==arr1[j]){
                count1++;}
    }
if(count1==0){
        System.out.print(arr2[i]+" ");
    }}}}