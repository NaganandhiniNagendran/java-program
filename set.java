import java.util.*;
public class set {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Set<Integer> set=new HashSet<>();
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        System.out.println("Duplicate element:");
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(!set.add(num)){
            System.out.println(num);
        }
    }
}
}