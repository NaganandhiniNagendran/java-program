public class SumofArray {

    public static void main(String[] args) {
        int[] arr={5,7,6,4,5};

        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
        }
        int fsum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum-=arr[i];
            if(sum==fsum){
                System.out.println(arr[i]);
                break;
            }
            fsum+=arr[i];
        }
    }
}