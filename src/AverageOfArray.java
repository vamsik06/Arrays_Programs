import java.util.Scanner;

public class AverageOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements:  ");
		int arr[] = new int[4];
		int max = arr[0];
		int sum =0;
		double avg =0;
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			avg=sum/arr.length;
			
		}
		System.out.println(avg);

	}

}
