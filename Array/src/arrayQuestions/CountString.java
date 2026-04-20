package arrayQuestions;

public class CountString {

	public static void main(String[] args) {

		char[]arr= {'N','O','2','6',' ', 'S','o','u','n','d'};

		int count=0;
		for(int i=0;i<arr.length;i++) {
			
			//if(Character.isUpperCase(arr[i]))
			
			//count Vowel
			//if(arr[i]=='A' || arr[i]=='I' || arr[i]=='E' ||  arr[i]=='O'|| arr[i]=='U')
			
			// count digit
			
			
			if(Character.isDigit(arr[i]))
				count++;
				
				
		}
		System.out.println("Count "+count);
	}

}
