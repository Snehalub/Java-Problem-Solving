import java.util.Scanner;

class program86
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int iNo = sobj.nextInt();

        if(iNo <= 1)
        {
            System.out.println("Number is not prime");
            return;
        }
        int iCount = 0;

        for(int i = 2; i < iNo; i++)     //Time complexity = n
        {
            if(iNo % i == 0)
            {
                iCount++;
                break;
            }
        }
           
        if(iCount == 0)
        {
            System.out.println("Number is prime");
        }
        else
        {
            System.out.println("Number is not prime");
        }
    }
    }
