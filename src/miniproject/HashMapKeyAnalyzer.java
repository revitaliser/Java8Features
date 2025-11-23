package miniproject;

import java.util.*;

public class HashMapKeyAnalyzer implements KeyAnalyzer{
    private Map<String, Integer> keyWithCount;
    private Queue<KeyWord> queue;

    public HashMapKeyAnalyzer() {
//        keyWithCount = new HashMap<>();
        keyWithCount = new LinkedHashMap<>();// ordered data
        keyWithCount = new TreeMap<>();// sorted order
        queue = new PriorityQueue<>(comparator);
    }
    Comparator<KeyWord> comparator = new Comparator<KeyWord>() {
        @Override
        public int compare(KeyWord o1, KeyWord o2) {
            return Integer.compare(o2.getCount(), o1.getCount());
        }
    };
    @Override
    public void storeKey(String key) {
         if (keyWithCount.containsKey(key)) {
              keyWithCount.put(key, keyWithCount.get(key)+1);
         } else {
             keyWithCount.put(key, 1);
         }
    }

    @Override
    public List<String> fetchKey() {
        return null;
    }

    @Override
    public Map<String, Integer> fetchKeysWithCount() {
        return keyWithCount;
    }
}
