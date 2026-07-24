import java.util.*;
public class Rev{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int temp=n;
    int rev=0;
    while(temp!=0){
        rev=rev*10+temp%10;
        temp/=10;
    }
    System.out.println(rev);

    
    int even=0;
    int odd=0;
    while(n!=0){
        int digit=n%10;
    if(digit%2==0)
        even++;
    
else
   odd++;
    
    n/=10;
}
    System.out.println(even);
    System.out.println(odd);
System.out.println(even*odd);

    }
}
