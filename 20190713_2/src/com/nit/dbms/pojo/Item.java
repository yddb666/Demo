package com.nit.dbms.pojo;

public class Item {
    public String key;
    public String value;

    public Item(String key, String value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return key;
    }
}