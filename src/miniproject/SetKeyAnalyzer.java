package miniproject;

import com.sun.jdi.Value;

import java.util.*;

public class SetKeyAnalyzer implements KeyAnalyzer{
    public Set<String> keySet;

    public SetKeyAnalyzer() {
//        keySet = new HashSet<>();
      //  keySet = new LinkedHashSet<>();
        keySet = new TreeSet<>();
    }
    @Override
    public void storeKey(String key) {
        keySet.add(key);
    }

    @Override
    public List<String> fetchKey() {
        return List.copyOf(keySet);
    }
}
