import java.util.*;
public class PlusoneAtEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr[] = {1,2,3,4,5,6}; // [1,2,3,4,6]
		int[] res = plus(arr);
		System.out.println(Arrays.toString(res));
	}
public static int[] plus(int[] arr) {
	for(int i=arr.length-1;i>=0;i--) {
		if(arr[i] < 9) {
			++arr[i];
			return arr;
		} else {
			arr[i] =0;
		}
	}
	
	int newArr[] = new int[arr.length+1];
	newArr[0]=1;
	return newArr;
}
}
