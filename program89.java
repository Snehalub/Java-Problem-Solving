class program89
{
    public static int getLCM(int a, int b)
    {
        int iMul = a * b;
        while(b != 0)
        {
        int temp = b;
        b = a%b;
        a = temp;
        }
        int ans = iMul / a;
        return ans;
    }
    
    public static void main(String A[])
    {
        System.out.println(getLCM(18,12));
    }
}