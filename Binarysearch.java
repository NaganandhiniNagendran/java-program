import java.util.*;
class Binarysearch{
    
    public static void main(String[] args){
        int[] arr={10,20,30,40,50};
        int target=40;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]==target){
            System.out.println(mid);
            break;
            }
            else if(arr[mid]<target)
            left=mid+1;
            else
            right=mid-1;
    }
}}