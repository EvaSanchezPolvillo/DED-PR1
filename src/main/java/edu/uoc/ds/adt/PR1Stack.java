package edu.uoc.ds.adt;


import edu.uoc.ds.adt.sequential.Stack;
import edu.uoc.ds.adt.sequential.StackArrayImpl;
import edu.uoc.ds.adt.util.Point;

public class PR1Stack {

    private final int capacity;

    private Stack<Point> stack;

    public PR1Stack(int capacity) {
        this.capacity = capacity;
        newStack();
    }

    public void newStack() {
        stack = new StackArrayImpl<>(capacity);
    }

    public Stack<Point> getStack() {
        return this.stack;
    }

    public void push(Point point) {
        this.stack.push(point);
    }

    public Point pop() {
        return this.stack.pop();
    }
}
