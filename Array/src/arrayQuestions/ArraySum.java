package arrayQuestions;

import java.util.Scanner;

public class ArraySum {

	public static void main(String[] args) {
     
		int a[]=new int[5]; int sum=0 ;double avg;
		Scanner r=new Scanner(System.in);
		System.out.println("Enter elements in array");
		
		for(int i=0;i<a.length;i++) {
			a[i]=r.nextInt();
		}
		System.out.print("array Elements"+" ");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+" ");
			sum=a[i]+sum;
		}
		avg=sum/5;

		System.out.println(" Sum of array: "+sum+ " "+avg);
		//System.out.println(avg);
	}

}
