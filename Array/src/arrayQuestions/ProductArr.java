package arrayQuestions;

public class ProductArr {

	public static void main(String[] args) {

		int prod=1;

		int[]arr= {5,12,4,21,8,2,3,7,9,11};
		 
		for(int i=0;i<arr.length;i++) {
		// if(arr[i]%2==0)
			
			//Odd No
			//if(arr[i]%2!=0)
			
			//Two Digit No
			//if(arr[i]>9 && arr[i]<100)
			
			//Positive no
			if(arr[i]>0)
			 prod*=arr[i];
		}
		System.out.println(prod);
	}

}
