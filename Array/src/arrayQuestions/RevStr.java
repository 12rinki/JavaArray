package arrayQuestions;

import java.util.Iterator;

public class RevStr {

	public static void main(String[] args) {

		String []arr= {"ThIS","ONE","DOING","HELLO","AM","I","HI BYE","ROCK","TALK","TOY"};

		for(int i=0;i<arr.length;i++) {
			String s=arr[i];
		
			String rev="";
			
			for(int j=0;j<s.length();j++) {
				char c=s.charAt(j);
				rev=c+rev;
			}
			System.out.println(rev);
				
			}
		}
	}


