import java.util.*;
public class HashMapCode
{
    public static void main(String Args[])
    {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 190);
        map.put("China", 200);
        map.put("Nepal", 5);
        map.put("US", 100);
        map.put("Canada", 50);
        map.put("Bangladesh", 100);
        ArrayList<String> keys = map.keySet();
        for (int i = 0; i < keys.size(); i++)
        {
            System.out.println(keys.get(i) + " : " + map.get(keys.get(i)));
        }
    }
    static class HashMap<K, V>
    {
        private class Node
        {
            K key;
            V value;
            public Node(K key, V value)
            {
                this.key = key;
                this.value = value;
            }
        }
        private int n;
        private int N;
        private LinkedList<Node> buckets[];
        @SuppressWarnings("unchecked")
        public HashMap()
        {
            this.N = 4;
            this.buckets = new LinkedList[N];
            for (int i = 0; i < N; i++)
            {
                this.buckets[i] = new LinkedList<>();
            }
        }
        private int HashFunction(K key)
        {
            int bi = key.hashCode();
            return Math.floorMod(bi, N);
        }
        private int SearchinLL(K key, int bi)
        {
            LinkedList<Node> ll = buckets[bi];
            for (int i = 0; i < ll.size(); i++)
            {
                if (ll.get(i).key.equals(key))
                {
                    return i;
                }
            }
            return -1;
        }
        @SuppressWarnings("unchecked")
        private void Rehash()
        {
            LinkedList<Node> oldBucket[] = buckets;
            N = N * 2;
            buckets = new LinkedList[N];
            for (int i = 0; i < N; i++)
            {
                buckets[i] = new LinkedList<>();
            }
            n = 0;
            for (int i = 0; i < oldBucket.length; i++)
            {
                LinkedList<Node> ll = oldBucket[i];

                for (int j = 0; j < ll.size(); j++)
                {
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        public void put(K key, V value)
        {
            int bi = HashFunction(key);
            int di = SearchinLL(key, bi);
            if (di == -1)
            {
                buckets[bi].add(new Node(key, value));
                n++;
            }
            else
            {
                Node node = buckets[bi].get(di);
                node.value = value;
            }
            double lambda = (double)n / N;
            if (lambda > 2.0)
            {
                Rehash();
            }
        }
        public V get (K key)
        {
            int bi = HashFunction(key);
            int di = SearchinLL(key, bi);
            if (di == -1)
            {
                return null;
            }
            else
            {
                Node node = buckets[bi].get(di);
                return node.value;
            }
        }
        public boolean containsKey (K key)
        {
            int bi = HashFunction(key);
            int di = SearchinLL(key, bi);
            if (di == -1)
            {
                return false;
            }
            else
            {
                return true;
            }
        }
        public V remove (K key)
        {
            int bi = HashFunction(key);
            int di = SearchinLL(key, bi);
            if (di == -1)
            {
                return null;
            }
            else
            {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }
        public boolean isEmpty ()
        {
            return n == 0;
        }
        public ArrayList<K> keySet ()
        {
            ArrayList<K> keys = new ArrayList<>();
            for (int i = 0; i < buckets.length; i++)
            {
                LinkedList<Node> ll = buckets[i];
                for (int j = 0; j < ll.size(); j++)
                {
                    Node node = ll.get(j);
                    keys.add(node.key);
                }
            }
            return keys;
        }
    }
}