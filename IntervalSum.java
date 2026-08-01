import java.util.Scanner;

public class IntervalClass {
	public static void main(String[] args) {
		 Scanner s=new Scanner(System.in);
		  System.out.println("enter start number:");
		  int start =s.nextInt();
		  System.out.println("enter end number:");
		  int end=s.nextInt();
		  int sum=0;
		  for(int i=start;i<=end;i++)
			  sum+=i;
		  System.out.println("sum of numbers from:"+ start + "to"+ end + "is:"+sum);
		
	}

}