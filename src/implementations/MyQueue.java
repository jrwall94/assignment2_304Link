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
	private MyDLL elements;
	
	public MyQueue() {
		elements = new MyDLL();
	}

	@Override
	public void enqueue(String toAdd) throws NullPointerException {
		elements.add(toAdd);
		
	}

	@Override
	public String dequeue() throws EmptyQueueException {
		if (elements.isEmpty()) throw new EmptyQueueException();
		
		String removed = elements.remove(0);
		return removed;
	}

	@Override
	public String peek() throws EmptyQueueException {
		if (elements.isEmpty()) throw new EmptyQueueException();
		
		return elements.get(0);
	}

	@Override
	public void dequeueAll() {
		elements.clear();
		
	}

	@Override
	public boolean isEmpty() {
		return elements.isEmpty();
	}

	@Override
	public boolean contains(String toFind) throws NullPointerException {
		if (toFind == null) throw new NullPointerException();
		
		return elements.contains(toFind);
	}

	@Override
	public int search(String toFind) {
		int index = elements.indexOf(toFind);
		if (index == -1) return -1;
		return index + 1; //1-Based position rather than 0-based

	}

	@Override
	public Iterator iterator() {
		return elements.iterator();
	}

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

	@Override
	public String[] toArray(String[] holder) throws NullPointerException {
		if (holder == null) throw new NullPointerException();
		
		return elements.toArray(holder);
	}

	@Override
	public int size() {
		return elements.size();
	}
    
}