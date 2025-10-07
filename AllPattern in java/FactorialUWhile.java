import java.util.Scanner;
public class FactorialUWhile
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int factorial=1;
		int i=1;
		while(i<=num)
		{
            factorial *=i;
            i++;
		}
		System.out.println("factorial of "+num+"is "+factorial);
	}
}