package org.kgromov;

import java.util.HashMap;
import java.util.Map;

public enum MenuOption {
    VIEW_PRODUCTS(1, "View Products"),
    INSERT_MONEY(2, "Insert Money"),
    CHECK_BALANCE(3, "Check Balance"),
    PURCHASE(4, "Purchase"),
    GET_CHANGE(5, "Get Change"),
    EXIT(6, "Exit");

    private final int number;
    private final String description;

    public static final Map<Integer, MenuOption> lookup = new HashMap<>();

    static {
        for (MenuOption option : MenuOption.values()) {
            lookup.put(option.number, option);
        }
    }

    MenuOption(int number, String description) {
        this.number = number;
        this.description = description;
    }

    public int getNumber() {
        return number;
    }

    public String getDescription() {
        return description;
    }

    public static MenuOption fromNumber(int number) {
        return lookup.get(number);
    }
}