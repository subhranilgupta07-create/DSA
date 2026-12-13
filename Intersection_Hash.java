import java.util.*;
public class Intersection_Hash
{
    public static void main (String Args[])
    {
        Scanner in = new Scanner (System.in);
        System.out.println("Enter no of elements in Array 1");
        int a = in.nextInt();
        int A[] = new int [a];
        System.out.println("Enter elements");
        for (int i = 0; i < a; i++)
        {
            A[i] = in.nextInt();
        }
        System.out.println("Enter no of elements in Array 2");
        int b = in.nextInt();
        int B[] = new int [b];
        System.out.println("Enter elements");
        for (int i = 0; i < b; i++)
        {
            B[i] = in.nextInt();
        }
        System.out.println("No of elements in the Intersection of Array 1 & 2 are: " + Intersect(A, B));
    }
    public static int Intersect (int A[], int B[])
    {
        HashSet <Integer> set = new HashSet <>();
        int c = 0;
        for (int i = 0; i < A.length; i++)
        {
            set.add(A[i]);
        }
        for (int i = 0; i < B.length; i++)
        {
            if (set.contains(B[i]))
            {
                c += 1;
                set.remove(B[i]);
            }
        }
        return c;
    }
}