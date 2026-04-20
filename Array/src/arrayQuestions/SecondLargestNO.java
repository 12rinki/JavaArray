package arrayQuestions;

public class SecondLargestNO {

	public static void main(String[] args) {

		int[]arr= {5,12,4,21,8,2,3,7,9,11};
		int max=arr[0], secondLargest=arr[0];
		 
		for(int i=0;i<arr.length;i++) {
			 
			if(arr[i]>max) {
				secondLargest=max;
				max=arr[i];
			}
			else if(arr[i]>secondLargest) {
				secondLargest=arr[i];
			}
		}
		System.out.println(secondLargest);
	}

}
