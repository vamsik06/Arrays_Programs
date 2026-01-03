import java.util.*;
public class UsingSetDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {5,5,7,8,8,9,9,10,10};
		
		Set<Integer> st = new HashSet<Integer>();
		Set<Integer> dup = new HashSet<Integer>();
		
		for(int num: arr) {
			if(!st.add(num)){
				dup.add(num);
			}
		}
		
		System.out.print(dup);

	}

}
