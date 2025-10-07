import java.util.Scanner;
public class ReverseNumberUFor
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int  revnum =0;
		for (int i=num;i !=0 ;i/=10 ) 
		
			revnum=revnum*10+i%10;

		System.out.println("Reverse Number"+revnum);
		
	}
}