import java.util.Scanner;
public class FactorialUDoWhile
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int factorial=1;
		int i=1;
		do
		{
			factorial *=i;
			i++;
		}while(i<=num);
		System.out.println("factorial"+num+"is "+factorial);
	}
}