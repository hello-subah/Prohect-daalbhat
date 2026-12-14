package dalbhat;

import java.util.*;

public class Restaurant {
    static List<Food> menu = new ArrayList<>();
    static Set<Integer> tables = new TreeSet<>();
    static Map<String, Customer> customers = new LinkedHashMap<>();

    static List<Integer> freeTables() {
        List<Integer> free = new ArrayList<>(tables);
        for (Customer c : customers.values())
            free.remove(Integer.valueOf(c.table));
        return free;
    }
}