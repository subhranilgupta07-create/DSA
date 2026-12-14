import java.util.*;
public class Itinerary_Hash
{
    public static void main (String Args[])
    {
        HashMap <String, String> map = new HashMap <>();
        map.put("Chennai", "Bangalore");
        map.put("Mumbai", "Delhi");
        map.put("Goa", "Chennai");
        map.put("Delhi", "Goa");
        String start = getStart(map);
        while (map.containsKey(start))
        {
            System.out.println(start);
            start = map.get(start);
        }
        System.out.println(start);
    }
    public static String getStart (HashMap <String, String> map)
    {
        HashMap <String, String> revMap = new HashMap <>();
        for (String key : map.keySet())
        {
            revMap.put(map.get(key), key);
        }
        for (String key : map.keySet())
        {
            if (!revMap.containsKey(key))
            {
                return key;
            }
        }
        return null;
    }
}