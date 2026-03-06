/**
 * The implementation of queue functionality. 
 * Author: Michelle Jiang 
 * Date: 2026-03-05
 */
public class Queue<T> extends SLL<T> implements QueueADT<T> {


    /** Add item onto tail of queue
     * @param value element to add
     */
    public void enqueue(T value) { 
        this.addLast(value);
    }

    /** Remove head item from the queue
     * @return element at head of queue 
     */
    public T dequeue() {
        return this.removeFirst();
    }

    /** Returns head item from the queue without removing
     * @return element at head of queue 
     */
    public T peek() {
            return this.head.getData();
    }

    /** Returns true if there are no elements to remove
     * @return true if queue is empty, false otherwise
     */
    public boolean isEmpty() {
            return this.head == null;
    }

    /** Returns number of elements in the queue
     * @return number of elements 
     */
    public int size() {
            return this.size;
    }

}
