package arrayQuestions;

public class SumArr {

	public static void main(String[] args) {

		int sum=0;

		int[]arr= {5,12,4,21,8,2,3,7,9,11};
		 
		for(int i=0;i<arr.length;i++) {
			//if(arr[i]%2==0)
			
			//Sum Odd
			//if(arr[i]%2!=0)
			
			//Sum Two DIgit NO
			//if(arr[i]>9 && arr[i]<100)
				
				//Sum positive
				
				if(arr[i]>0)
				sum+=arr[i];
			
		}
		System.out.println(sum);
	}

}
