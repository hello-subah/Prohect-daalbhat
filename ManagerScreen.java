package dalbhat;

import javax.swing.*;

public class ManagerScreen {
    static void open() {
        JTextField table = new JTextField();
        JTextField food = new JTextField();
        JTextField price = new JTextField();

        Main.show("Management",
                new JLabel("New table number"), table,
                Main.button("Add Table", () -> {
                    String t = table.getText().trim();
                    if (!t.matches("[1-9]\\d{0,2}")) Main.msg("Enter a table number from 1 to 999");
                    else if (!Restaurant.tables.add(Integer.parseInt(t))) Main.msg("Table already exists");
                    else {
                        Main.msg("Table added");
                        table.setText("");
                    }
                }),
                new JLabel("Food name"), food,
                new JLabel("Price (Tk)"), price,
                Main.button("Add Food", () -> {
                    String f = food.getText().trim(), p = price.getText().trim();
                    if (f.isEmpty() || !p.matches("\\d+(\\.\\d+)?")) Main.msg("Enter a food name and a valid price");
                    else {
                        Restaurant.menu.add(new Food(f, Double.parseDouble(p)));
                        Main.msg("Food added");
                        food.setText("");
                        price.setText("");
                    }
                }),
                Main.button("Bookings and Orders", () -> {
                    String text = "Free tables: " + Restaurant.freeTables();
                    for (Customer c : Restaurant.customers.values())
                        text += "\nTable " + c.table + " | " + c.name + " (" + c.phone + ") " + c.orders;
                    Main.msg(text);
                }),
                Main.button("Done (Free a Table)", () -> {
                    String t = JOptionPane.showInputDialog(Main.frame, "Which table number is done?");
                    if (t == null) return;
                    for (Customer c : Restaurant.customers.values()) {
                        if (c.table != 0 && t.trim().equals(String.valueOf(c.table))) {
                            Main.msg("Table " + c.table + " done. Bill: " + c.bill + " Tk");
                            c.table = 0;
                            c.orders.clear();
                            c.bill = 0;
                            return;
                        }
                    }
                    Main.msg("That table is not booked");
                }),
                Main.button("Back", Main::home));
    }
}