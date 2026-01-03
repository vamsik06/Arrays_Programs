import java.util.Arrays;

public class MergeSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = {1,2,3,0,0,0};
		int[] arr2 = {2,5,6};
		int m =3;
		int n =arr2.length;
		int len = m+n;
		int merged[] = new int[len];
		
		for(int i=0;i<arr1.length;i++) {
			merged[i] = arr1[i];
		}
		for(int i=0;i<arr2.length;i++) {
			merged[m+i] = arr2[i];
		}
		Arrays.sort(merged);
		System.out.print("[");
		for(int i=0;i<merged.length;i++) {
			
			if(merged[i]==0) {
				continue;
			}
			System.out.print(merged[i]);
			if(i<merged.length-1) {
				System.out.print(", ");
			}
		}
		System.out.print("]");
	}

}
