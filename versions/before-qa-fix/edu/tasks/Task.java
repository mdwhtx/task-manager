package edu.tasks;

public final class Task {
    private final int id;
    private final String title;
    private boolean done;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
    }
    public int id() { return id; }
    public String title() { return title; }
    public boolean done() { return done; }
    public void complete() { done = true; }
    @Override public String toString() {
        return id + " [" + (done ? "done" : "open") + "] " + title;
    }
}
