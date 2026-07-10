import java.util.*;
class Anagram{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string one:");
        String str1=sc.nextLine();
        System.out.println("Enter the string two:");
        String str2=sc.nextLine();
        if(str1.length()!=str2.length())
        {
            System.out.println("Not an Anagram");
            return;
        }
        int arr1[]=new int[26];
        int arr2[]=new int[26];
    for(int i=0;i<str1.length();i++){
         arr1[str1.charAt(i) -'a']++;
         arr2[str2.charAt(i) -'a']++;
    }
   

  
    if(Arrays.equals(arr1,arr2)){
        System.out.println("Anagram");
    }
    else{
        System.out.println("Not Anagram");
    }
    }
}
        
