import java.util.*;
class program100
{
    /**
     * @param A
     */
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int n;
        n = sobj.nextInt();

        int arr[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = sobj.nextInt();
        }

        int hash[] = new int[13];
        for(int i = 0; i < n; i++)
        {
            hash[arr[i]] += 1;
        }

        int q;
        q = sobj.nextInt();
        while(q-- > 0)
        {
            int number;
            number = sobj.nextInt();

            System.out.println("Frequency is : ");
            System.out.println(hash[number]);

        }
       
    }
}