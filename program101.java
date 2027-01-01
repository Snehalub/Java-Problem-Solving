import java.util.Scanner;

class program101
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        String s;
        s= sobj.nextLine();

        int hash[] = new int[26];
        for(int i = 0; i < s.length(); i++)
        {
            hash[s.charAt(i) - 'a']++;
        }


        int q;
        q = sobj.nextInt();
        while(q-- > 0)
        {
            char c;
            c = sobj.next().charAt(0);

            System.out.println("Frequency is : ");
            System.out.println(hash[c - 'a']);
        }
    }
}