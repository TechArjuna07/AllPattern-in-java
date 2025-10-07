import java.util.Scanner;
class Table{
    public static void main(String[] args) 
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the number you want to print table");
        int no=s.nextInt();

        for(int i=1;i<=10;i++)
        {
            System.out.println(no+"x"+i+"="+no*i);
        }
        
    }
}
