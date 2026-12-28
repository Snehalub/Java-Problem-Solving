class program94
{
    public static boolean PrimeNumber(int iNo)
    {
        if(iNo <= 1)
        {
            return false;
        }
        int iCount = 0;
        for(int i = 2; i <= iNo; i++)
        {
            if(iNo % i == 0)
            {
                iCount++;
                break;
            }
        }
        if(iCount == 0)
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
        System.out.println(PrimeNumber(7));
    }
}