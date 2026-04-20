package arrayQuestions;
//import java.util.Arrays;
import java.util.Scanner;

public class ArrayQues {

	public static void main(String[] args) {
  /*  String a[]= {"Learn","coding","keypoints"};
    System.out.println(Arrays.toString(a));
    
    System.out.println("asList"+Arrays.asList(a));
    
    int arr[][]= {{10,20},{20,40},{49,67}};
    
    System.out.println(Arrays.deepToString(arr));*/

   int a[]= new int[5];
   Scanner r=new Scanner(System.in);
   System.out.print("Enter element in array");
   
   for(int i=0;i<a.length;i++) {
	   a[i]=r.nextInt();
   }
		System.out.print("array elements ");
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
		System.out.print("\narray reverse elements ");
            for(int i=a.length-1;i>=0;i--) {
            	System.out.print(a[i]+" ");
            }
	}

}
