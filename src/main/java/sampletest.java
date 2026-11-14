import java.util.HashSet;
import java.util.Set;

public  class sampletest {
		
public static void main(String[] args) {
	

	int[] arr= {1,2,4,6,8};
	int len= arr.length;
	int max=8;
	Set<Integer> s = new HashSet<Integer>();
	for(int i=0;i<len;i++) {
	s.add(arr[i]);
	}
/*
 * for(int num : arr) { s.add(num); }
 */	
	System.out.print("Missing numbers: ");
    for (int i = 1; i <=max; i++) {
        if (!s.contains(i)) {
            System.out.print(i + " ");
        }
    }
}
	
}






