import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Hash {
    public static void main(String[] args) {
        HashMap<String,Integer> mp=new HashMap<>();
        HashMap<String,Integer> mp1=new LinkedHashMap<>();
        TreeMap<Integer,String> mp2=new TreeMap<>();

        HashMap<String,ArrayList<Integer>> mp3=new HashMap<>();
        mp.put("GIRI",99);
        mp.put("HARISH",87);
        mp.put("ARJUN",101);

        for(HashMap.Entry<String,Integer> e: mp.entrySet()){
            System.out.println("Name: "+e.getKey()+" = "+e.getValue());
        }
System.err.println();
          mp1.put("GIRI",99);
        mp1.put("HARISH",87);
        mp1.put("ARJUN",101);

        for(HashMap.Entry<String,Integer> e: mp1.entrySet()){
            System.out.println("Name: "+e.getKey()+" = "+e.getValue());
        }

        System.err.println();
          mp2.put(99,"GIRI");
        mp2.put(87,"HARISH");
        mp2.put(101,"ARJUN");

        for(HashMap.Entry<Integer,String> e: mp2.entrySet()){
            System.out.println("Name: "+e.getKey()+" = "+e.getValue());
        }
        String str="care";
        String str1="race";
        HashMap<Character,Integer> freq=new LinkedHashMap<>();

        for(int i=0;i<str.length();i++){
            freq.put(str.charAt(i),freq.getOrDefault(str.charAt(i), 0)+1);

        }

        for(int i=0;i<str1.length();i++)
        {
            if(!freq.containsKey(str1.charAt(i)))
            {
                System.out.println("Not an Anogram")Q;
                return;
            }
            freq.put(str1.charAt(i),freq.getOrDefault(str1.charAt(i), 0)-1);
        }
for(HashMap.Entry<Character,Integer>e:freq.entrySet()){
    if(e.getValue()!=0)
    {
        System.out.println("Not an Anagrom");
        return;
    }

            System.out.println(e.getKey()+"="+e.getValue());
         }
         System.out.println("Anagrom");
    }
}
