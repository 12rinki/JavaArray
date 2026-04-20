package arrayQuestions;

public class CapStr {

	public static void main(String[] args) {

		String []arr= {"ThIS","ONE","DOING","HELLO","AM","I","HI BYE","ROCK","TALK","TOY"};

		for(int i=0;i<arr.length;i++) {
			
			char f = Character.toUpperCase(arr[i].charAt(0));
			String e = arr[i].substring(1).toLowerCase() ;
			System.out.println(f + e); 
		}
	}

}
