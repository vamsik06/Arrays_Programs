import java.util.*;
public class PracticeArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {5,5,7,8,8,9,9,10,10};
		//[5,7,8,9,10,_,_,_,_]
		int k=0;
		int n = arr.length;
		Set<Integer> st = new HashSet<>();
		String[]  newStr= new String[arr.length];
		
		for(int num : arr) {
			if(st.add(num)) {
				newStr[k++] = String.valueOf(num);
			}
		}
		
		for(int i =k;i<n;i++) {
			newStr[i] = "_";
		}
		System.out.print("[");
		for(int i=0;i<newStr.length;i++) {
		System.out.print(newStr[i]);
		if(i<arr.length-1) {
			System.out.print(", ");
		}
		}
		System.out.print("]");
	}
}
