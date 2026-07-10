import java.util.*;
class Studentmanage{
   
            int id;
            String name;
            String address;
            boolean Result;
            double mark;

             public static void main(String[] args){
                Scanner sc=new Scanner(System.in);
        Studentmanage s=new Studentmanage();

        /*s.id=1;
        s.name="Nandyyy";
        s.address="Salem";
        s.mark=55.9;
        s.Result=true;*/
System.out.println("Enter the ID:");
s.id=sc.nextInt();
sc.nextLine();

System.out.println("Enter the Name:");
s.name=sc.nextLine();
System.out.println("Enter the Mark:");
s.mark=sc.nextDouble();
sc.nextLine();
System.out.println("Enter the address:");
s.address=sc.nextLine();
System.out.println("Enter the Result:");
s.Result=sc.nextBoolean();

            System.out.println("id"+"="+s.id);
            System.out.println("name"+"="+s.name);
            System.out.println("address"+"="+s.address);
            System.out.println("result"+"="+s.Result);
            System.out.println("mark"+"="+s.mark);

        }
    }
