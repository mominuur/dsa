package utils;

/**
 * A generic node for a Doubly Linked List.
 *
 * @param <T> The type of data stored in the node.
 */
public class DoublyLinkedListNode<T> {
    private T data;
    private DoublyLinkedListNode<T> prev;
    private DoublyLinkedListNode<T> next;

    public DoublyLinkedListNode(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public DoublyLinkedListNode<T> getPrev() {
        return prev;
    }

    public void setPrev(DoublyLinkedListNode<T> prev) {
        this.prev = prev;
    }

    public DoublyLinkedListNode<T> getNext() {
        return next;
    }

    public void setNext(DoublyLinkedListNode<T> next) {
        this.next = next;
    }

    /**
     * Returns the previous node, creating it if it doesn't exist.
     *
     * @param defaultVal The default value for the new node if created.
     * @return The previous DoublyLinkedListNode.
     */
    public DoublyLinkedListNode<T> getOrCreatePrev(T defaultVal) {
        if (this.prev == null) {
            DoublyLinkedListNode<T> newNode = new DoublyLinkedListNode<>(defaultVal);
            this.prev = newNode;
            newNode.next = this;
        }
        return this.prev;
    }

    /**
     * Returns the next node, creating it if it doesn't exist.
     *
     * @param defaultVal The default value for the new node if created.
     * @return The next DoublyLinkedListNode.
     */
    public DoublyLinkedListNode<T> getOrCreateNext(T defaultVal) {
        if (this.next == null) {
            DoublyLinkedListNode<T> newNode = new DoublyLinkedListNode<>(defaultVal);
            this.next = newNode;
            newNode.prev = this;
        }
        return this.next;
    }
}