import java.util.*;
class SecondLargest{
    public static void main(String[] arg){
        System.out.print("Enter the Array size:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        //Input
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    //         int min=arr[0];
    //         //  for(int i=0;i<arr.length;i++){
    //         for(int i=0;i<n;i++){
    //             if(arr[i]<min){
    //                 min=arr[i];
    //             }
    //             }
    //             System.out.print(min);

    //     }


    // }
/////////////////////////////////////////////////////////////////////////////////////////////





//////////////////////////////////////////////////SECOND LARGEST//////////////////////////////


//     int largest=Integer.MIN_VALUE;
//     int second=Integer.MIN_VALUE;
//     for(int i=0;i<n;i++){
//         if(arr[i]>largest){
//             second=largest;
//             largest=arr[i];
//         }
//         else if(arr[i]>second&&arr[i]!=largest){
//             second=arr[i];
//         }
//     }
//         if(second==Integer.MIN_VALUE){
//         System.out.print("NO second");

//     }

//     else{
//         System.out.println(largest);
//         System.out.println(second);
//     }
//     }

// }

//////////////////////////////////////////////////////////////////////////////





//////////////////////////////THIRD largest////////////////////////////////////



// int largest=Integer.MAX_VALUE;
// int second=Integer.MAX_VALUE;
// int third=Integer.MAX_VALUE;
// for(int i=0;i<n;i++){
//     if(arr[i]<largest){
//         third=second;
//         second=largest;
//         largest=arr[i];
//     }
//     else if(arr[i]<third&&arr[i]!=second){
//         third=second;
//         second=arr[i];
//     }
//     else if(arr[i]<second&&arr[i]!=largest){
//         second = arr[i];
//     }
//    }
// if(third==Integer.MAX_VALUE){
//     System.out.println("NO");
// }
// else{
//     System.out.println(largest);
//     System.out.println(second);
//     System.out.println(third);
// }
//     }
// }

//////////////////////////////////////////////////////////////////////////////////////////////////





//////////////////////////DUPLICATE NUMBER////////////
// int duplicate=0;
for(int i=0;i<n;i++){
    for(int j=i+1;j<n;j++){
        if(arr[i]==arr[j]){
           System.out.println(arr[i]);
}
}
}
    }
}
//////////////////////////////////////////////////////////////////////////
/// 
/// 
/// 
/// 
////////////////////////////