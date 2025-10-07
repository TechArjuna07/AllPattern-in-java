import java.util.Scanner;
public class ReverseNumberUdoWhile
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();

		int revnum=0;
		do
		{
			int i=num%10;
			revnum=revnum*10+i;
			num/=10;
		}while(num !=0);
		System.out.println("Reverse Number"+revnum);
	}
}