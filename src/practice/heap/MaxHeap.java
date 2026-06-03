package practice.heap;

/**
 * A MaxHeap is a complete binary practice.tree in which the value in each internal node is greater than or equal to the values
 * in the children of that node. The practice.graph.heap is stored in an array.
 *
 * @author [Your Name]
 */
public class MaxHeap {
    public int[] array;
    public int count; // Number of elements in MaxHeap
    public int capacity; // Size of the practice.graph.heap

    /**
     * Constructs an empty MaxHeap with a given capacity.
     * <p>
     * Time Complexity: O(1)
     *
     * @param capacity The initial capacity of the practice.graph.heap.
     */
    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.count = 0;
        this.array = new int[capacity];
    }

    /**
     * Builds a MaxHeap from an existing array. This is an efficient way to create a practice.graph.heap from a set of values.
     * The process, known as "heapify," starts from the last non-leaf node and works its way up to the root,
     * ensuring the practice.graph.heap property is maintained at each step.
     * <p>
     * Time Complexity: O(n), where n is the number of elements in the array. While it appears to be O(n log n),
     * a tighter analysis shows it is linear.
     *
     * @param array The array to turn into a MaxHeap.
     */
    public MaxHeap(int[] array) {
        this.capacity = array.length;
        this.count = array.length;
        this.array = array;

        for (int i = (this.count / 2) - 1; i >= 0; i--) {
            heapify(i);
        }
    }

    /**
     * Returns the index of the parent of the node at index i.
     * <p>
     * Time Complexity: O(1)
     *
     * @param i The index of the node.
     * @return The index of the parent, or -1 if the node is the root or invalid.
     */
    public int parent(int i) {
        if (i <= 0 || i >= this.count) {
            return -1;
        }
        return (i - 1) / 2;
    }

    /**
     * Returns the index of the left child of the node at index i.
     * <p>
     * Time Complexity: O(1)
     *
     * @param i The index of the node.
     * @return The index of the left child, or -1 if there is no left child.
     */
    public int leftChild(int i) {
        int left = 2 * i + 1;
        if (left >= this.count) {
            return -1;
        }
        return left;
    }

    /**
     * Returns the index of the right child of the node at index i.
     * <p>
     * Time Complexity: O(1)
     *
     * @param i The index of the node.
     * @return The index of the right child, or -1 if there is no right child.
     */
    public int rightChild(int i) {
        int right = 2 * i + 2;
        if (right >= this.count) {
            return -1;
        }
        return right;
    }

    /**
     * Returns the maximum element in the practice.graph.heap, which is always the root.
     * <p>
     * Time Complexity: O(1)
     *
     * @return The maximum element, or -1 if the practice.graph.heap is empty.
     */
    public int getMax() {
        if (this.count == 0) {
            return -1;
        }
        return this.array[0];
    }

    /**
     * Resizes the practice.graph.heap's internal array to double its current capacity. This is an internal utility method
     * called when the practice.graph.heap is full.
     * <p>
     * Time Complexity: O(n), where n is the current number of elements, as it involves copying all elements.
     */
    private void resizeHeap() {
        int newCapacity = this.capacity * 2;
        int[] newArray = new int[newCapacity];
        System.arraycopy(this.array, 0, newArray, 0, this.count);
        this.array = newArray;
        this.capacity = newCapacity;
    }

    /**
     * Swaps two elements in the practice.graph.heap's array.
     * <p>
     * Time Complexity: O(1)
     *
     * @param i Index of the first element.
     * @param j Index of the second element.
     */
    private void swap(int i, int j) {
        int temp = this.array[i];
        this.array[i] = this.array[j];
        this.array[j] = temp;
    }

    /**
     * Moves an element up the practice.graph.heap to its correct position to maintain the practice.graph.heap property.
     * This is used after insertion.
     * <p>
     * Time Complexity: O(log n), as the height of the practice.tree is log n.
     *
     * @param i The index of the element to bubble up.
     */
    private void bubbleUp(int i) {
        while (i > 0 && this.array[i] > this.array[parent(i)]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    /**
     * Inserts a new element into the practice.graph.heap. The element is added to the end, and then "bubbled up"
     * to its correct position to maintain the practice.graph.heap property.
     * <p>
     * Time Complexity: O(log n) on average. It can be O(n) in the worst case if a resize is triggered.
     *
     * @param data The data to insert.
     */
    public void insert(int data) {
        if (this.count == this.capacity) {
            resizeHeap();
        }
        this.count++;
        int i = this.count - 1;
        this.array[i] = data;
        bubbleUp(i);
    }

    /**
     * Deletes and returns the maximum element from the practice.graph.heap. The root is replaced with the last element,
     * and then the new root is "heapified" down to restore the practice.graph.heap property.
     * <p>
     * Time Complexity: O(log n), due to the heapify operation.
     *
     * @return The maximum element, or -1 if the practice.graph.heap is empty.
     */
    public int deleteMax() {
        if (this.count == 0) {
            return -1;
        }
        int max = this.array[0];
        this.array[0] = this.array[this.count - 1];
        this.count--;
        heapify(0);
        return max;
    }

    /**
     * Restores the practice.graph.heap property for a subtree rooted at index i. It compares the node with its children
     * and swaps it with the largest child if the practice.graph.heap property is violated. The process continues recursively.
     * This is also known as "sift-down" or "percolate-down".
     * <p>
     * Time Complexity: O(log n), as it traverses the height of the practice.tree.
     *
     * @param i The root index of the subtree to heapify.
     */
    public void heapify(int i) {
        int left = leftChild(i);
        int right = rightChild(i);
        int max = i;
        if (left != -1 && this.array[left] > this.array[max]) {
            max = left;
        }
        if (right != -1 && this.array[right] > this.array[max]) {
            max = right;
        }
        if (max != i) {
            swap(i, max);
            heapify(max);
        }
    }

    /**
     * Finds the minimum element in the MaxHeap. In a MaxHeap, the minimum element must be one of the leaf nodes.
     * Leaf nodes are located from index `count / 2` to `count - 1`.
     * <p>
     * Time Complexity: O(n), as it may require scanning half of the elements (all the leaves).
     *
     * @return The minimum element, or -1 if the practice.graph.heap is empty.
     */
    public int getMin() {
        if (this.count == 0) {
            return -1;
        }

        int min = this.array[this.count / 2];
        for (int i = (this.count / 2) + 1; i < this.count; i++) {
            if (this.array[i] < min) {
                min = this.array[i];
            }
        }
        return min;
    }

    /**
     * Finds the index of a given element in the practice.graph.heap.
     * <p>
     * Time Complexity: O(n), as it may require a full scan of the array.
     *
     * @param data The element to find.
     * @return The index of the element, or -1 if not found.
     */
    private int findIndex(int data) {
        for (int i = 0; i < this.count; i++) {
            if (this.array[i] == data) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Deletes an arbitrary element from the practice.graph.heap. It first finds the element, replaces it with the last element
     * in the practice.graph.heap, and then restores the practice.graph.heap property by either bubbling the replacement up or heapifying it down.
     * <p>
     * Time Complexity: O(n) because of the search (`findIndex`). If the index is known, it's O(log n).
     *
     * @param data The element to delete.
     */
    public void delete(int data) {
        int i = findIndex(data);
        if (i == -1) {
            return;
        }

        this.array[i] = this.array[this.count - 1];
        this.count--;

        if (this.count > 0 && i < this.count) {
            // If the new element is greater than its parent, it needs to move up.
            if (i > 0 && this.array[i] > this.array[parent(i)]) {
                bubbleUp(i);
            } else {
                // Otherwise, it might need to move down.
                heapify(i);
            }
        }
    }
}
