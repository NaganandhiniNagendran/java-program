import java.util.*;
class Replace{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Paragraph:");
        String n=sc.nextLine();
        System.out.println("Enter the old para:");
        String a=sc.nextLine();
        System.out.println("Enter the new Para:");
        String b=sc.nextLine();
        String result=n.replace(a,b);
        System.out.println(result);
    }
}