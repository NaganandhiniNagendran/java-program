import java.util.*;
public class Roundno{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
            for(int i=1;i<10;i++){
                if(n%10>=5){
                if((n+i)%10==0){
                    System.out.println(n+i);
                }}else if(n%10<=5){
                    if((n-i)%10==0){
                    System.out.println(n-i);}
                }else{
                    System.out.println(n);
                }
            }
        }
    }