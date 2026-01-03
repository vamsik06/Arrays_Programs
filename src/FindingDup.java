
public class FindingDup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {5,5,7,8,8,9,9,10,10};
		int x =0;
		for(int i=1;i<arr.length;i++) {
			if(arr[i] !=arr[x]) {
				x+=1;
				arr[x] = arr[i];
			}
		}
		System.out.print("[");
		for(int i=0;i<=x;i++) {
			System.out.print(arr[i]);
			if(i<x) {
				System.out.print(", ");
			}
		}
		System.out.print("]");

	}

}
