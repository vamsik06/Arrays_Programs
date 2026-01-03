import java.util.Scanner;

public class AscendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements:  ");
		int arr[] = new int[4];
		int store[] = new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<=i;j++) {
			if(arr[i] < arr[j]) {
				store[i] = arr[i];
			} 
			else {
				arr[i+1] = arr[i];
			}
		}
	}
		for(int i=0;i<store.length;i++) {
			System.out.println(store[i]);
		}

  }

}
