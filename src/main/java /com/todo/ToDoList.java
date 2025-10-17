package com.todo;

import java.util.*;

public class ToDoList {
    /** Next id to assign to a new item */
    private int nextId = 1;

    /** Store items in insertion order */
    private final Map<Integer, ToDoItem> items = new LinkedHashMap<>();

    /** Add a new item */
    public ToDoItem add(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Item text cannot be empty");
        }
        ToDoItem item = new ToDoItem(nextId, text.trim());
        items.put(nextId, item);
        nextId++;
        return item;
    }

    /** Delete by id */
    public boolean delete(int id) {
        return items.remove(id) != null;
    }

    /** Return all items in insertion order */
    public List<ToDoItem> list() {
        return new ArrayList<>(items.values());
    }
}
