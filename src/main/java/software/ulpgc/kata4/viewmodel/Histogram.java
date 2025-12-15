package software.ulpgc.kata4.viewmodel;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer> {
    private final Map<Integer, Integer> histogram;

    public Histogram(Map<String, String> labels) {
        histogram = new HashMap<>();
    }

    public void put(int bin) {
        histogram.put(bin, count(bin) + 1);

    }

    public int count(int bin) {
        return histogram.getOrDefault(bin, 0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return histogram.keySet().iterator();
    }

    public String title() {
        return null;
    }

    public String x() {
        return null;
    }

    public String y() {
        return null;
    }

    public String legend() {
        return null;
    }
}
