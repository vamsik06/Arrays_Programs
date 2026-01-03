import java.util.*;
public class ReverseAnArray {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Elements:  ");
	int arr[] = new int[5];
	for(int i=0;i<arr.length;i++) {
		arr[i] = sc.nextInt();
	}
	System.out.print("[");
	for(int i=arr.length-1;i>=0;i--) {
		System.out.print(arr[i]);
		if(i!=0) {
			System.out.print(", ");
		}
	}
	System.out.print("]");
	}

}
