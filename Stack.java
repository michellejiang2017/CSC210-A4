/**
 * Implementation of stack functionality. 
 * Author: Michelle Jiang 
 * Date: 2026-03-05
 */
public class Stack<T> extends SLL<T> implements StackADT<T> {
    /** Add item onto stack
     * @param value element to add 
     */
    public void push(T value) { 
        NodeSL<T> newNode = new NodeSL<T>(value, this.head); 
        this.head = newNode;
    }

    /** Remove top item from the stack
     * @return element at top of stack */
    public T pop() { 
            NodeSL<T> oldHead = this.head;
            this.head = this.head.getNext();
            return oldHead.getData(); 
    }

    /** Returns top item from the stack without removing
     * @return element at top of stack 
     */
    public T peek() { 
            return this.head.getData();
    }

    /** Returns true if there are no elements to pop
     * @return true if stack is empty, false otherwise 
     */
    public boolean isEmpty() {
            return this.head == null;
    }

    /** Returns number of elements in the stack
     * @return number of elements 
     */
    public int size() { 
            return this.size;
    }
}
