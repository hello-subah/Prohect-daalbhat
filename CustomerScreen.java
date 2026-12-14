package dalbhat;

import javax.swing.*;

public class CustomerScreen {
    static void open(Customer c) {
        JComboBox<Integer> tables = new JComboBox<>(Restaurant.freeTables().toArray(new Integer[0]));
        JComboBox<Food> foods = new JComboBox<>(Restaurant.menu.toArray(new Food[0]));
        JSpinner qty = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));

        Main.show("Hello, " + c.name,
                new JLabel(c.table == 0 ? "Choose a free table" : "Your table: " + c.table),
                tables,
                Main.button("Book Table", () -> {
                    Integer t = (Integer) tables.getSelectedItem();
                    if (c.table != 0) Main.msg("You already have table " + c.table);
                    else if (t == null) Main.msg("No table is available");
                    else {
                        c.table = t;
                        Main.msg("Table " + t + " booked");
                        open(c);
                    }
                }),
                new JLabel("Food menu and price"),
                foods,
                new JLabel("Quantity"),
                qty,
                Main.button("Order Food", () -> {
                    Food f = (Food) foods.getSelectedItem();
                    if (c.table == 0) Main.msg("Please book a table first");
                    else if (f == null) Main.msg("The menu is empty");
                    else {
                        int q = (Integer) qty.getValue();
                        c.orders.add(f.name + " x " + q + " = " + f.price * q + " Tk");
                        c.bill += f.price * q;
                        Main.msg("Order placed");
                    }
                }),
                Main.button("My Bill", () ->
                        Main.msg(String.join("\n", c.orders) + "\nTotal: " + c.bill + " Tk")),
                Main.button("Cancel Order", () -> {
                    c.orders.clear();
                    c.bill = 0;
                    Main.msg("Order cancelled");
                }),
                Main.button("Cancel Table Booking", () -> {
                    c.table = 0;
                    c.orders.clear();
                    c.bill = 0;
                    Main.msg("Booking cancelled");
                    open(c);
                }),
                Main.button("Log out", Main::home));
    }
}