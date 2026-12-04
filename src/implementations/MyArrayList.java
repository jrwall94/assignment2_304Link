package implementations;

import java.util.NoSuchElementException;
import utilities.Iterator;
import utilities.ListADT;

/**
 * A dynamic array-based implementation of the {@link ListADT} interface, for
 * use in CPRG 304 at SAIT.
 * <p>
 * This class stores {@link String} elements in an internally managed array that
 * grows automatically when capacity is reached. The growth amount is determined
 * by a configurable growth rate expressed as a decimal percentage of the
 * current array length (e.g., {@code 0.25} means 25% growth). All index
 * parameters are zero-based unless otherwise noted.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyArrayList<E>}), allowing any object type to be stored in the list.
 * Generic programming is outside the scope of CPRG 304 and has therefore been
 * omitted. All element fields, parameters, and return types are fixed as
 * {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyArrayList implements ListADT {
	/**
	 * The number of elements currently in the list.
	 */
	private int size = 0;
	/**
	 * The array that stores the elements. It starts with room for 10.
	 */
	private String[] elements = new String[10];

	/**
	 * How much the array grows when it is full, as a fraction of its current
	 * length. The default 1.0 doubles the array.
	 */
	private double growthRate = 1.0;

	/**
	 * Returns how many elements are in the list.
	 *
	 * @return the number of elements in the list
	 */
	@Override
	public int size() {
		return this.size;
	}

	/**
	 * Removes every element from the list, leaving it empty.
	 */
	@Override
	public void clear() {
		for (int i = 0; i < size; i++) {
			elements[i] = null;
		}
		size = 0;

	}

	/**
	 * Adds an element at the given position. Any elements at or after that position
	 * move one place to the right. The array grows if it is full.
	 *
	 * @param index the position to add at, from 0 to the size
	 * @param toAdd the element to add
	 * @return {@code true} when the element is added
	 * @throws NullPointerException      if {@code toAdd} is {@code null}
	 * @throws IndexOutOfBoundsException if {@code index} is out of range
	 */
	@Override
	public boolean add(int index, String toAdd) throws NullPointerException, IndexOutOfBoundsException {

		if (index < 0 | index > size) {
			throw new IndexOutOfBoundsException("Invalid index: " + index);
		}
		if (toAdd == null) {
			throw new NullPointerException("Added string cannot be null");
		}
		if (size == elements.length) {
			growArray();
		}

		for (int i = size; i > index; i--) {
			elements[i] = elements[i - 1];
		}

		elements[index] = toAdd;
		size++;
		return true;

	}

	/**
	 * Adds an element to the end of the list. The array grows if it is full.
	 *
	 * @param toAdd the element to add
	 * @return {@code true} when the element is added
	 * @throws NullPointerException if {@code toAdd} is {@code null}
	 */
	@Override
	public boolean add(String toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Added string cannot be null");
		}
		if (size == elements.length) {
			growArray();
		}
		elements[size] = toAdd;
		size++;
		return true;
	}

	/**
	 * Adds every element from another list to the end of this list, in the same
	 * order. The elements are copied first, so adding a list to itself is safe.
	 *
	 * @param toAdd the list whose elements are added
	 * @return {@code true} if any elements were added, or {@code false} if
	 *         {@code toAdd} was empty
	 * @throws NullPointerException if {@code toAdd} is {@code null}
	 */
	@Override
	public boolean addAll(ListADT toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("The list to add cannot be null");
		}

		if (toAdd.size() == 0) {
			return false;
		}
		;

		String[] items = new String[toAdd.size()];
		Iterator source = toAdd.iterator();

		for (int i = 0; i < items.length; i++) {
			items[i] = source.next();
		}

		for (String item : items) {
			add(item);
		}

		return true;
	}

	/**
	 * Returns the element at the given position.
	 *
	 * @param index the position of the element, from 0 to size - 1
	 * @return the element at that position
	 * @throws IndexOutOfBoundsException if {@code index} is out of range
	 */
	@Override
	public String get(int index) throws IndexOutOfBoundsException {
		if (index < 0) {
			throw new IndexOutOfBoundsException("The index cannot be less than 0");
		}
		if (index >= size) {
			throw new IndexOutOfBoundsException("The index " + index + ", is out of bounds for list size " + size);
		}
		return elements[index];

	}

	/**
	 * Removes the element at the given position and returns it. Elements after it
	 * move one place to the left.
	 *
	 * @param index the position to remove, from 0 to size - 1
	 * @return the removed element
	 * @throws IndexOutOfBoundsException if {@code index} is out of range
	 */
	@Override
	public String remove(int index) throws IndexOutOfBoundsException {
		if (index < 0) {
			throw new IndexOutOfBoundsException("The index cannot be less than 0");
		}
		if (index >= size) {
			throw new IndexOutOfBoundsException("The index " + index + ", is out of bounds for list size " + size);
		}

		String temp = elements[index];

		for (int i = index; i < size - 1; i++) {
			elements[i] = elements[i + 1];
		}
		size--;
		elements[size] = null;
		return temp;

	}

	/**
	 * Removes the first element that matches the given text and returns it.
	 *
	 * @param toRemove the element to remove
	 * @return the removed element, or {@code null} if it is not in the list
	 * @throws NullPointerException if {@code toRemove} is {@code null}
	 */
	@Override
	public String remove(String toRemove) throws NullPointerException {
		if (toRemove == null) {
			throw new NullPointerException("The String to remove cannot be null");
		}

		int foundIndex = -1;

		for (int i = 0; i < size; i++) {
			if (toRemove.equals(elements[i])) {
				foundIndex = i;
				break;
			}

		}

		// If not found
		if (foundIndex == -1) {
			return null;
		}

		String foundString = elements[foundIndex];

		for (int i = foundIndex; i < size - 1; i++) {
			elements[i] = elements[i + 1];
		}
		size--;
		elements[size] = null;
		return foundString;

	}

	/**
	 * Replaces the element at the given position.
	 *
	 * @param index    the position to replace, from 0 to size - 1
	 * @param toChange the new element
	 * @return the old element
	 * @throws NullPointerException      if {@code toChange} is {@code null}
	 * @throws IndexOutOfBoundsException if {@code index} is out of range
	 */
	@Override
	public String set(int index, String toChange) throws NullPointerException, IndexOutOfBoundsException {
		if (toChange == null) {
			throw new NullPointerException("The String to change cannot be null");
		}
		if (index < 0) {
			throw new IndexOutOfBoundsException("The index cannot be less than 0");
		}
		if (index >= size) {
			throw new IndexOutOfBoundsException("The index " + index + ", is out of bounds for list size " + size);
		}

		String changed = elements[index];
		elements[index] = toChange;
		return changed;

	}

	/**
	 * Checks whether the list has no elements.
	 *
	 * @return {@code true} if the list is empty
	 */
	@Override
	public boolean isEmpty() {
		if (size == 0) {
			return true;
		}
		return false;
	}

	/**
	 * Checks whether the list has an element that matches the given text.
	 *
	 * @param toFind the element to look for
	 * @return {@code true} if it is in the list
	 * @throws NullPointerException if {@code toFind} is {@code null}
	 */
	@Override
	public boolean contains(String toFind) throws NullPointerException {
		if (toFind == null) {
			throw new NullPointerException("The String to find cannot be null");
		}

		for (String string : elements) {
			if (toFind.equals(string)) {
				return true;
			}
		}

		return false;

	}

	/**
	 * Finds the position of the first element that matches the given text.
	 *
	 * @param toFind the element to look for
	 * @return the position, or -1 if it is not in the list
	 * @throws NullPointerException if {@code toFind} is {@code null}
	 */
	@Override
	public int indexOf(String toFind) throws NullPointerException {
		if (toFind == null) {
			throw new NullPointerException("The String to find cannot be null");
		}

		for (int i = 0; i < size; i++) {
			if (toFind.equals(elements[i])) {
				return i;
			}
		}

		return -1;

	}

	/**
	 * Copies the list's elements into an array, in order. Makes a new array if the
	 * one given is too small.
	 *
	 * @param toHold the array to copy into
	 * @return an array holding every element of the list
	 * @throws NullPointerException if {@code toHold} is {@code null}
	 */
	@Override
	public String[] toArray(String[] toHold) throws NullPointerException {
		if (toHold == null) {
			throw new NullPointerException("The provided array cannot be null");
		}

		if (toHold.length < size) {
			toHold = new String[size];
		}

		for (int i = 0; i < size; i++) {
			toHold[i] = elements[i];
		}

		return toHold;

	}

	/**
	 * Returns an iterator over the list's elements, from first to last. The
	 * iterator works on a copy, so later changes to the list do not affect it.
	 *
	 * @return an iterator for this list
	 */
	@Override
	public Iterator iterator() {
		return new ArrayListIterator();
	}

	private class ArrayListIterator implements Iterator {
		private final String[] deepCopy;
		private int nextIndex = 0;

		private ArrayListIterator() {
			deepCopy = new String[size];
			for (int i = 0; i < size; i++) {
				deepCopy[i] = elements[i];
			}
		}

		/**
		 * Checks whether there are elements left.
		 *
		 * @return {@code true} if there is another element
		 */
		@Override
		public boolean hasNext() {
			if (nextIndex < deepCopy.length) {
				return true;
			}
			return false;
		}

		/**
		 * Returns the next element and moves forward by one.
		 *
		 * @return the next element
		 * @throws NoSuchElementException if there are no elements left
		 */
		@Override
		public String next() throws NoSuchElementException {
			if (!hasNext()) {
				throw new NoSuchElementException("No more elements in the array!");
			}

			String next = deepCopy[nextIndex];
			nextIndex++;
			return next;

		}
	}

	/**
	 * Grows the ArrayList capacity by the defined growth rate, double by default.
	 */
	private void growArray() {
		int increase = (int) Math.max(1, Math.floor(elements.length * growthRate));
		int newSize = elements.length + increase;

		String[] larger = new String[newSize];
		for (int i = 0; i < elements.length; i++) {
			larger[i] = elements[i];
		}
		elements = larger;
	}

	/**
	 * Sets the growth rate
	 * 
	 * @param newGrowthRate the new growth rate as a fraction of the current
	 * @throws IllegalArgumentException if {@code newGrowthRate} is 0 or less
	 */
	public void changeGrowthRate(double newGrowthRate) {
		if (newGrowthRate <= 0) {
			throw new IllegalArgumentException("Growth rate must be positive and not 0");
		}
		this.growthRate = newGrowthRate;

	}

}