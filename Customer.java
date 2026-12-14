package dalbhat;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    String name, phone;
    int table = 0;              // 0 means no table booked
    double bill = 0;
    List<String> orders = new ArrayList<>();

    Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}