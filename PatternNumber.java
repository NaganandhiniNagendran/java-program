import java.util.*;
public class PatternNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Rows:");
        int n=sc.nextInt();
       int  temp=0;
        for(int i=1;i<=n;i++){
            for(int j=i;j<n;j++){
                System.out.print("  ");
}
            temp=temp+i;
   int start=temp;
   for(int j=1;j<=i;j++){
     System.out.print(start+"   ");
      start--;
     }
System.out.println();
    }
}

    }

