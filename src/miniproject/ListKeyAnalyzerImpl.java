package miniproject;

import com.sun.jdi.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ListKeyAnalyzerImpl implements KeyAnalyzer{

    List<String> keys;

    public ListKeyAnalyzerImpl() {
        keys = new ArrayList<>();
    }
    @Override
    public void storeKey(String key) {
           keys.add(key);
    }

    @Override
    public List<String> fetchKey() {
        return keys;
    }

}
