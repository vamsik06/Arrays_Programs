import java.util.*;
public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {5,5,7,8,8,9,9,10,10};
		int n = arr.length;
		
		Set<Integer> set = new HashSet<>();
		String[] result = new String[arr.length];
		int index = 0;
		for(int i=0;i<arr.length;i++) {
			if(set.add(arr[i])) {
				result[index++] = String.valueOf(arr[i]); 
			}
		}
		
		for(int i = index;i<n;i++) {
			result[i] = "_";
			
		}
		
		System.out.println(Arrays.toString(result));
		

	}

}
