package academy.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Множество с поддержкой следующих операций за O(1): add, remove, contains, getRandom */
public class RandomizedSet<T> {
    private final List<T> list = new ArrayList<>();
    private final Map<T, Integer> index = new HashMap<>();
    private final Random random;

    public RandomizedSet(Random rnd) {
        this.random = rnd;
    }

    public boolean add(T el) {
        if (index.containsKey(el)) {
            return false;
        }
        index.put(el, list.size());
        list.add(el);
        return true;
    }

    public boolean contains(T el) {
        return index.containsKey(el);
    }

    public boolean remove(T el) {
        Integer idx = index.remove(el);
        if (idx == null) {
            return false;
        }
        int lastIdx = list.size() - 1;
        if (idx != lastIdx) {
            T last = list.get(lastIdx);
            list.set(idx, last);
            index.put(last, idx);
        }
        list.remove(lastIdx);
        return true;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public T getRandom() {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(random.nextInt(list.size()));
    }
}
