
public class SmallestAndLargestValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {10,20,30,40,50,60,07};
		int minval = min(arr);
		int maxval = max(arr);
		System.out.println("min: "+minval);
		System.out.println("max: "+maxval);
		
	}
	public static int min(int[] arr) {
		
		int min=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min= arr[i];
			}
		}
	
	return min;
	}
	public static int max(int[] arr) {
		int max=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
	}

	
}
