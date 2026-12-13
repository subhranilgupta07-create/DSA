import java.util.*;
public class Majority_Element_Hash
{
    public static void main (String Args[])
    {
        Scanner in = new Scanner (System.in);
        System.out.println("Enter no of elements");
        int n = in.nextInt();
        int nums[] = new int [n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++)
        {
            nums[i] = in.nextInt();
        }
        System.out.println("Elements occuring more than n/3 times are:");
        majorityElement(nums);
    }
    public static void majorityElement(int nums[])
    {
        HashMap <Integer, Integer> map = new HashMap <>();
        for (int i = 0; i < nums.length; i++)
        {
            if (map.containsKey(nums[i]))
            {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
            else
            {
                map.put(nums[i], 1);
            }
        }
        for (int key : map.keySet()) 
        {
            if (map.get(key) > nums.length / 3) 
            {
                System.out.println(key);
            }
        }
    }
}