import java.util.*;
public class GroupRec
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = in.nextInt();
        System.out.println(grouping(n));
        in.close();
    }
    public static int grouping(int n)
    {
        if(n <= 1)
        {
            return 1;
        }
        return grouping (n - 1) + (n - 1)* grouping(n - 2);
    }
}