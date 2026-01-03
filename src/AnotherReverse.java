import java.util.Scanner;

public class AnotherReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements:  ");
		int arr[] = new int[5];
		int rev[] = new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		
		int j=rev.length-1;
		
		for(int i=0;i<arr.length;i++) {
			rev[j] = arr[i];
			j--;
		}
		System.out.print("[");
		for(int i=0;i<rev.length;i++) {
			System.out.print(rev[i]);
			if(i!=rev.length-1) {
				System.out.print(", ");
			}
		}
		System.out.print("]");
	}
	

}
