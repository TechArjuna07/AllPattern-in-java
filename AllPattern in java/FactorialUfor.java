import java.util.Scanner;
public class FactorialUfor
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int Factorial =1;

		for (int i=1;i<=num ;i++ ) 
		{
			Factorial *=i;
		}
		System.out.println("Factorial of "+num+"is"+Factorial);
	}
}