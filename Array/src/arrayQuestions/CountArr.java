package arrayQuestions;

public class CountArr {

	public static void main(String[] args) {
 
		int count=0;

		int[]arr= {5,12,4,21,8,2,3,7,9,11};
		 
		for(int i=0;i<arr.length;i++) {
			//if(arr[i]%2==0)
			// Count no divisble by 5
			if(arr[i]%5==0)
			 count++;
		}
		System.out.println(count);

	}

}
