package arrayQuestions;

public class ArrayChar {

	public static void main(String[] args) {

		char[]arr= {'N','O',2,6, 'S','o','u','n','d'};
		 System.out.println("Character\tASCII");
		for(int i=0;i<arr.length;i++) {
			System.out.println( i+1+" "+arr[i]+"\t\t " +(int)arr[i]);
		}
	}

}
