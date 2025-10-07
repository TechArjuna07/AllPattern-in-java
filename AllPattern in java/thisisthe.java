import java.util.Scanner;
public class thisisthe
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the Number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		if(a>b && a>c)
		{
			System.out.println("a is greter ");
		}
		else
        {
        	System.out.println("b is greter");
        }
         else{
         	System.out.println(" c is greter");
         }
	}
}