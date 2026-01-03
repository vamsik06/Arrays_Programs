import java.util.Scanner;

public class MergingTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr1[] = new int[3];
		int arr2[] = new int[3];
		int length = arr1.length+arr2.length;
		int mergedArray[] = new int[length];
		int sum =0;
		System.out.println("Enter elements  for array 1");
		for(int i=0;i<arr1.length;i++) {
			arr1[i] = sc.nextInt();
		}
		System.out.println("Enter elements  for array 1");
		for(int i=0;i<arr2.length;i++) {
			arr2[i] = sc.nextInt();
		}
		
		for(int i=0;i<arr1.length;i++) {
			mergedArray[i]+=arr1[i];
		}
		
		for(int i=0;i<arr2.length;i++) {
			mergedArray[arr1.length +i] = arr2[i];
		}
		System.out.print("[");
		for(int i=0;i<mergedArray.length;i++) {
			System.out.print(mergedArray[i]);
			if(i < mergedArray.length -1) {
				System.out.print(", ");
			}
		}
		System.out.print("]");
		
	}

}
