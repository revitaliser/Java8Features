package miniproject;

import com.sun.jdi.Value;

import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;

public interface KeyAnalyzer {

    void storeKey(String key);

    List<String> fetchKey();

    default Map<String, Integer> fetchKeysWithCount() {
        return null;
    }
}
