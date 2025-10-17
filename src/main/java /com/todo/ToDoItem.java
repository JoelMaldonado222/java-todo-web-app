package com.todo;



import java.time.LocalDateTime;

public class ToDoItem {
    /** Unique id within the list (1, 2, 3, ...) */
    public final int id;

    /** The task description */
    public final String text;

    /** Timestamp when the item was created */
    public final LocalDateTime createdAt;

    /** Optional "done" marker (future extension) */
    public boolean done;

    /** Create a new item with the given id and text. */
    public ToDoItem(int id, String text) {
        this.id = id;
        this.text = text;
        this.createdAt = LocalDateTime.now();
        this.done = false;
    }
}
