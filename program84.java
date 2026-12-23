import java.util.Scanner;

class program84
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int iNo = 0;
        int iDigit = 0;
        int iSum = 0;
        iNo = sobj.nextInt();

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iSum = iSum + iDigit;
            iNo = iNo / 10;
        }
        System.out.println(iSum);
    }
}