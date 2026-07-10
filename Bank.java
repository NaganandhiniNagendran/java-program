import java.util.*;
public class Bank{
    public static void main(String[] args){
        BankAccount b=new BankAccount(1,"vijay",52,"saving");
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("Welcome to our Bank Application");
            System.out.println("1----->Get Details");
            System.out.println("2----->Deposit");
            System.out.println("3----->Withrawal");
            System.out.println("4----->Get Balance");
            System.out.println("5----->Exit");

            System.out.println("Enter your choice:");
            int choice=sc.nextInt();

            if(choice==1){
                b.getDetails();
            }
            else if(choice==2){
                System.out.print("enter the amount to deposit:");
                int amount=sc.nextInt();
                b.deposit(amount);
              //  int amount(amount);
            
            }
            else if(choice==3)
            {
            System.out.println("Enter the amount to withdraw:");
            int amount=sc.nextInt();
             b.withdrawal(amount);
            }
            else if(choice==4)
            {
            b.getBalance();
            }
             else if(choice==5)
             {
                System.out.println("Thank you for visiting........");
                break;
             }
             else
             {
             System.out.println("Invalid!");
             }
        }
    }
}

class BankAccount{
    int id;
    String name;
    int age;
    String accountType;
    double balance=0.0;

    public BankAccount(int id,String name,int age,String accountType){
        this.id=id;
        this.name=name;
        this.age=age;
        this.accountType=accountType;

    }

    

   /* public BankAccount(){
        System.out.println("Object is created");
    }
    public BankAccount(int a)
    {
        System.out.println("This is Parameterized");
    }*/


   public void getDetails(){
    System.out.println("Name:"+this.name+"Id:"+this.id+"age:"+this.age+"Account Tye:"+this.accountType);
   }
   public void deposit(int amount){
    this.balance+=amount;
    System.out.println("Rs."+amount+"was deposited successfully");
   }

   public void withdrawal(int amount){
    if(this.balance>=amount){
        balance-=amount;
        System.out.println("Rs."+amount+"was debibted Successfully");
    }
    else{
        System.out.println("Insufficient balance");
    }
   }
   
   public void getBalance(){
    System.out.println("This is you blanace:"+this.balance);
   }
   
}