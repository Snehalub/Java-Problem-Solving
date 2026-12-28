class program93
{
    public static boolean checkPerfectNumber(int iNo)
    {
        int iSum = 0;
        
        for(int i = 1; i < iNo; i++)
        {
            if(iNo % i == 0)
            {
                iSum = iSum + i;
            }
        }
        if(iSum == iNo)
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
        System.out.println(checkPerfectNumber(6));
    }
}