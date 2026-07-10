import java.util.*;
class ReverseString{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Paragraph:");
        String n=sc.nextLine();
        char[] arr=n.toCharArray();
        int right=n.length()-1;
        int left=0;
        while(right>=left){
            if(arr[right]==' '||arr[right]==',' ||arr[right]=='-'||arr[right]=='!'||arr[right]=='?')
            {
                right--;}

            
            else if(arr[left]==' '||arr[left]==','||arr[left]=='-'||arr[left]=='!'||arr[left]=='?')
            {
                left++;
            }
            else{
                char temp=arr[right];
            arr[right]=arr[left];
            arr[left]=temp;
            right--;
            left++;
            }
        }
        for(int i=0;i<n.length();i++){
            System.out.print(arr[i]);
        }
    }
}