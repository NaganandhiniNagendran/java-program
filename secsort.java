import java.util.*;
class secsort{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the Array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
            //Selection Sort
            for(int i=0;i<n-1;i+=2){
                int min=i;
               
                    for(int j=i+2;j<n;j+=2){
                        if(arr[j]<arr[min]){
                            min=j;
                        }
                    }
                int temp=arr[min];
                arr[min]=arr[i];
                arr[i]=temp;
                    }

                for(int i=1;i<n-1;i+=2){
                    int max=i;
                    for(int j=i+2;j<n;j+=2){
                        if(arr[j]>arr[max])
                        {
                            max=j;
                        }
                    }
                      int temp=arr[max];
                arr[max]=arr[i];
                arr[i]=temp;
                    }

                //

            System.out.println("Sorted array");
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
