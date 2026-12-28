class program92
{
    public static boolean isAmstrongNum(int iNo)
    {
        int iSum = 0;
        int originalNum = iNo;

        while(iNo != 0)
        {
            int iDigit = iNo % 10;
            int cubeOfDigits = iDigit*iDigit*iDigit;
            iSum = iSum + cubeOfDigits;
            iNo = iNo/10;
        }

        if(iSum == originalNum)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String A[])
    {
        System.out.println(isAmstrongNum(153));
    }
}