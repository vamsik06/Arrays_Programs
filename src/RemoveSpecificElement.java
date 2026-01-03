import java.util.*;
public class RemoveSpecificElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {3,2,2,3,3};
		System.out.println("Remaining Values: "+Dup(arr));
		

	}
	
	public static int Dup(int[] arr) {
		int k =0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to delete....");
		int val = sc.nextInt();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] !=val) {
				arr[k++] = arr[i];
			}
		}
		System.out.print("[");
		for(int i=0;i<k;i++) {
			System.out.print(arr[i]);
			if(i<k-1) {
				System.out.print(", ");
			}
			
		}
		System.out.println("]");
		return k;
	}

}
