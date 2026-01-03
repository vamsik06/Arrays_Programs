import java.util.Scanner;

public class CopyingArrays2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] arr = {10,20,30,40,50};
		int newArr[] = new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			newArr[i] =  arr[i];
		}
		System.out.print("[");
		for(int i=0;i<newArr.length;i++) {
			System.out.print(newArr[i]);
			if(i < newArr.length-1) {
				System.out.print(", ");
			}
		}
		System.out.print("]");

	}

}
