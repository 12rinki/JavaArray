package arrayQuestions;

import java.util.Scanner;

public class CarryOutFunction {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int sum=0,carry=0,op=0;
		
		while(a>0||b>0) {
			
			sum=a%10+b%10 +carry;
			carry=sum/10;
			op+=carry;
			a=a/10;
			b=b/10;
		}
		System.out.println(op);
		
	}

}
