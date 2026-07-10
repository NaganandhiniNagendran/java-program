import java.util.*;
class test{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size:");
        int n=sc.nextInt();
        ArrayList<Integer> even=new ArrayList<>();
                ArrayList<Integer> odd=new ArrayList<>();


        // int arr[]=new int[n];
         System.out.println("Enter the array:");
         for(int i=0;i<n;i++)
         {
            int num=sc.nextInt();

         }
         if(num%2==0)
         even.add(num);
         else
         odd.add(num);
      //   arr[i]=sc.nextInt();

    }
    Collections.sort(even);
    Collections.sort(odd,Collections.reverseOrder());
    System.out.println("Output:");
    for(int x:even)
    System.out.print(x+" ");
    for(int )
}