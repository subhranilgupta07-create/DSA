import java.util.*;
public class BackTracking
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        printPerm(str, "", 0);
        in.close();
    }
    public static void printPerm(String str, String perm, int idx)
    {
        if (str.length() == 0)
        {
            System.out.println(perm);
            return;
        }
        for (int i = 0; i < str.length(); i++)
        {
            char currChar = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i + 1);
            printPerm(newStr, perm + currChar, idx + 1);
        }
    }
}