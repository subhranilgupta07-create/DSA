import java.util.*;
public class PlaceTilesRec
{
    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the dimensions of the floor (m x n):");
        int m = in.nextInt();
        int n = in.nextInt();
        int ways = countWays(m, n);
        System.out.println("Number of ways to place tiles: " + ways);
        in.close();
    }
    public static int countWays(int m, int n) 
    {
        if (m == n) 
        {
            return 2;
        }
        if (m < n) 
        {
            return 1;
        }
        return countWays(m - 1, n) + countWays(m - n, n);
    }
}