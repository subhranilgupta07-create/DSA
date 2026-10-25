import java.util.*;
public class SubsetsRec
{
    public static void main(String[] args)
    {
        System.out.println("Enter n: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> subset = new ArrayList<>();
        generateSubsets(n, subset);
        in.close();
    }
    public static void generateSubsets(int n, ArrayList<Integer> subset)
    {
        if (n == 0)
        {
            System.out.println(subset);
            return;
        }
        subset.add(n);
        generateSubsets(n - 1, subset);
        subset.remove(subset.size() - 1);
        generateSubsets(n - 1, subset);
    }
}