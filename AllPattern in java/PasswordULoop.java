import java.util.Scanner;
public class PasswordULoop
{
	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner (System.in);
	    int pin1 =143;
	    int duration =2000;
	    panchal:
	    for (; ; ) 
	    {
	        int attempt=3;
      do{
      	System.out.println("Enter your pin: ");
      	int pin2 =sc.nextInt();
      	if(pin1 ==pin2)
      	{
      		System.out.println("Your Phone Has Beem Uncockde ");
      		break panchal;
      	}
      	else{
      		System.out.println("Wrong Pin & Attempts Left"+(attempt-1));
      		if((attempt-1)==0)
      		{
      			System.out.println("Try After Some Time");
      		}
      	}
      	attempt--;
      }while (attempt>0);{

      }
       
	    }	
	}
}