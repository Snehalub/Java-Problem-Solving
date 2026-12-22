import java.util.Scanner;

class program83
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int iNo = 0;
        int iDigit = 0;
        int iCount = 0;
        iNo = sobj.nextInt();

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            System.out.println(iDigit);
            iCount++;
            iNo = iNo / 10;
        }
        System.out.println(iCount);
    }
}