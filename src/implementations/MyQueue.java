package implementations;

import exceptions.EmptyQueueException;
import utilities.Iterator;
import utilities.QueueADT;

/**
 * A doubly linked list-backed implementation of the {@link QueueADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class delegates all storage to an internal {@link MyDLL}, treating
 * index {@code 0} as the front of the queue and the last index as the back.
 * {@link #enqueue(String)} appends to the back; {@link #dequeue()} and
 * {@link #peek()} access the front. A queue follows a
 * <strong>First-In, First-Out (FIFO)</strong> ordering policy: the first
 * element enqueued is the first one returned.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyQueue<E>}), allowing any object type to be stored in the queue.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyQueue implements QueueADT
{
	/**
	 * The doubly linked list used to store the elements of this queue.
	 * The element at index {@code 0} represents the front of the queue,
	 * while the element at the last index represents the back.
	 */
	private MyDLL elements;
	
	/**
	 * Constructs an empty queue backed by a new {@link MyDLL} instance.
	 * The queue is initialized with no elements.
	 */
	public MyQueue() {
		elements = new MyDLL();
	}

	/**
	 * Adds the specified element to the back of the queue.
	 * Elements are appended in the order they are received, preserving
	 * the First-In, First-Out (FIFO) ordering policy.
	 *
	 * @param toAdd the String element to add to the queue
	 * @throws NullPointerException if the specified element is null
	 */
	@Override
	public void enqueue(String toAdd) throws NullPointerException {
		elements.add(toAdd);
		
	}

	/**
	 * Removes and returns the element at the front of the queue.
	 * The remaining elements retain their original FIFO ordering.
	 *
	 * @return the String element removed from the front of the queue
	 * @throws EmptyQueueException if the queue contains no elements
	 */
	@Override
	public String dequeue() throws EmptyQueueException {
		if (elements.isEmpty()) throw new EmptyQueueException();
		
		return elements.remove(0);
	}

	/**
	 * Retrieves the element at the front of the queue without removing it.
	 * Calling this method does not modify the contents of the queue.
	 *
	 * @return the String element currently at the front of the queue
	 * @throws EmptyQueueException if the queue contains no elements
	 */
	@Override
	public String peek() throws EmptyQueueException {
		if (elements.isEmpty()) throw new EmptyQueueException();
		
		return elements.get(0);
	}

	/**
	 * Removes all elements from the queue.
	 * After this operation, the queue contains no elements and is empty.
	 */
	@Override
	public void dequeueAll() {
		elements.clear();
		
	}

	/**
	 * Determines whether the queue currently contains any elements.
	 *
	 * @return {@code true} if the queue contains no elements;
	 *         {@code false} otherwise
	 */
	@Override
	public boolean isEmpty() {
		return elements.isEmpty();
	}

	/**
	 * Determines whether the specified element exists in the queue.
	 *
	 * @param toFind the String element to search for
	 * @return {@code true} if the specified element is found;
	 *         {@code false} otherwise
	 * @throws NullPointerException if the specified element is null
	 */
	@Override
	public boolean contains(String toFind) throws NullPointerException {
		if (toFind == null) throw new NullPointerException();
		
		return elements.contains(toFind);
	}

	/**
	 * Searches the queue for the specified element and returns its position.
	 * The position is one-based, with the front of the queue represented
	 * by position {@code 1}.
	 *
	 * @param toFind the String element to search for
	 * @return the one-based position of the first occurrence of the element,
	 *         or {@code -1} if the element is not found
	 */
	@Override
	public int search(String toFind) {
		int index = elements.indexOf(toFind);
		if (index == -1) return -1;
		return index + 1; //1-Based position rather than 0-based

	}

	/**
	 * Creates and returns an iterator over the elements in the queue.
	 * The elements are traversed from the front of the queue to the back,
	 * following their FIFO ordering.
	 *
	 * @return an iterator over the elements contained in the queue
	 */
	@Override
	public Iterator iterator() {
		return elements.iterator();
	}

	/**
	 * Determines whether this queue contains the same elements as the
	 * specified queue in the same order.
	 * Two queues are considered equal if they have the same size and
	 * corresponding elements are equal.
	 *
	 * @param that the queue to compare with this queue
	 * @return {@code true} if both queues contain the same elements
	 *         in the same order; {@code false} otherwise
	 */
	@Override
	public boolean equals(QueueADT that) {
		if (that == null || that.size() != this.size()) return false;
		
		Iterator thisIterator = this.iterator();
		Iterator thatIterator = that.iterator();
		
		while (thisIterator.hasNext()) {
			if (!(thisIterator.next().equals(thatIterator.next()))) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Returns the elements of the queue in an array, ordered from the
	 * front of the queue to the back.
	 * The provided array is used when it is large enough; otherwise,
	 * a new array of the appropriate size is returned.
	 *
	 * @param holder the array into which the queue elements are copied
	 * @return an array containing the elements of the queue in FIFO order
	 * @throws NullPointerException if the specified array is null
	 */
	@Override
	public String[] toArray(String[] holder) throws NullPointerException {
		if (holder == null) throw new NullPointerException();
		
		return elements.toArray(holder);
	}

	/**
	 * Returns the number of elements currently stored in the queue.
	 *
	 * @return the number of elements in the queue
	 */
	@Override
	public int size() {
		return elements.size();
	}
    
}