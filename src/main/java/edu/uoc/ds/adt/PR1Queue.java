package edu.uoc.ds.adt;


import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;
import edu.uoc.ds.adt.util.Point;

public class PR1Queue {

    private final int capacity;

    private Queue<Point> queue;

    public PR1Queue(int capacity) {
        this.capacity = capacity;
        newQueue();
    }

    public void newQueue() {
        queue = new QueueArrayImpl<>(capacity);
    }

    public Queue<Point> getQueue() {
        return this.queue;
    }

    public void add(Point point) {
        this.queue.add(point);
    }

    public Point poll() {
        return this.queue.poll();
    }
}
