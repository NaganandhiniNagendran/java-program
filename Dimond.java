import java.util.*;
class Dimond{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Size:");
        int n=sc.nextInt();
        //upper case

        for(int i=1;i<=n;i+=2){
            for(int j=n;j>i;j-=2){
                System.out.print(" ");

            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        
    }
    //lower case
    
        for(int i=n-1;i>0;i-=2){
            for(int j=n;j>i;j-=2){
                System.out.print(" ");

            }
            for(int j=1;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        
    }

}
}