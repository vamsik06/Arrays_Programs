import java.util.Scanner;

public class SumOfEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements:  ");
		int arr[] = new int[4];
		int sum =0;
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i] %2 ==0) {
				sum+=arr[i];
			}
		}
		
		System.out.println(sum);

	}

}
