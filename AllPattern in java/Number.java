import java.util.Scanner;

public class Number
{
	public static boolean isAtomorphic(int num)
	{
      int square=num*num;

      while (num>0)
      {
      	if(num%10 != square%10)
      	{
      		return false;
      	}
      	num=num/10;
      	square=square/10;

      }
      return true;
  }
      public static void main(String[] args) 
      {
      	Scanner sc=new Scanner (System.in);
      	System.out.println("Enter the number:");
      	int num=sc.nextInt();
      System.out.println((isAtomorphic(num))?"is a isAtomorphic number":"not isAtomorphic number");
      }
	}
