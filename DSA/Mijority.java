
import java.util.*;

public class Mijority
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		ArrayList<Integer> nums = new ArrayList<>();
		
		HashMap<Integer, Integer> hm = new HashMap<>();
		
		for(int i = 0; i < n; i++) {
		    int ele = sc.nextInt();
		    nums.add(ele);
		}
		
		for(int i = 0; i < n; i++) {
		    int count = hm.getOrDefault(nums.get(i), 0) + 1;
		    hm.put(nums.get(i), count);
		}
		
	    int max = 0;
	    int secmax = 0;
	    int maxc = 0;
	    
	    for(int num: hm.keySet()) {
	        if(hm.get(num) > maxc) {
	            max = num;
	            maxc = hm.get(num);
	        }
	    }
	
	    hm.remove(max);
	    maxc = 0;
	    
	    for(int num: hm.keySet()) {
	        if(hm.get(num) > maxc) {
	            secmax = num;
	            maxc = hm.get(num);
	        }
	    }
	    
	    System.out.println("Result: "+max * secmax);
	}
}