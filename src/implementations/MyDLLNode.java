package implementations;

/**
 * A single node in a doubly linked list (DLL), used as the building block for
 * {@link MyDLL} in CPRG 304 at SAIT.
 * <p>
 * Each node stores a {@link String} element and maintains two directional
 * references: a predecessor ({@code pred}) pointing to the node immediately
 * before it in the chain, and a successor ({@code succ}) pointing to the node
 * immediately after it. A {@code null} predecessor indicates the node is the
 * head of the list; a {@code null} successor indicates it is the tail.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code DLLNode<E>}), allowing any object type to be stored in the node.
 * Generic programming is outside the scope of CPRG 304 and has therefore been
 * omitted. All element fields, parameters, and return types are fixed as
 * {@link String} throughout this class and its usages.
 * </p>
 */
public class MyDLLNode {
	// Attributes

	/** The {@link String} element stored in this node. */
	private String element;

	/**
	 * Reference to the predecessor node immediately before this node in the chain,
	 * or {@code null} if this node is the head.
	 */
	private MyDLLNode pred;

	/**
	 * Reference to the successor node immediately after this node in the chain, or
	 * {@code null} if this node is the tail.
	 */
	private MyDLLNode succ;

	// Constructors

	/**
	 * Constructs a node that holds the given element and is linked to the nodes on
	 * either side of it.
	 *
	 * @param element the element to store in this node
	 * @param pred    the node before this one, or {@code null} if this node is the
	 *                head
	 * @param succ    the node after this one, or {@code null} if this node is the
	 *                tail
	 */
	public MyDLLNode(String element, MyDLLNode pred, MyDLLNode succ) {
		this.element = element;
		this.pred = pred;
		this.succ = succ;
	}

	/**
	 * Creates a node that holds the given element and is not linked to any other
	 * node yet.
	 *
	 * @param element the element to store in this node
	 */
	public MyDLLNode(String element) {
		this.element = element;
		this.pred = null;
		this.succ = null;
	}

	// Getters and Setters

	/**
	 * Returns the element stored in this node.
	 *
	 * @return the element in this node
	 */
	public String getElement() {
		return this.element;
	}

	/**
	 * Replaces the element stored in this node.
	 *
	 * @param element the new element
	 */
	public void setElement(String element) {
		this.element = element;
	}

	/**
	 * Returns the node before this one.
	 *
	 * @return the previous node, or {@code null} if this node is the head
	 */
	public MyDLLNode getPred() {
		return this.pred;
	}

	/**
	 * Sets the node before this one.
	 *
	 * @param pred the new previous node, or {@code null} if this node is the head
	 */
	public void setPred(MyDLLNode pred) {
		this.pred = pred;
	}

	/**
	 * Returns the node after this one.
	 *
	 * @return the next node, or {@code null} if this node is the tail
	 */
	public MyDLLNode getSucc() {
		return this.succ;
	}

	/**
	 * Sets the node after this one.
	 *
	 * @param succ the new next node, or {@code null} if this node is the tail
	 */
	public void setSucc(MyDLLNode succ) {
		this.succ = succ;
	}

	/**
	 * Returns this node's element and the elements of the nodes on either side of
	 * it. Only the neighbours' elements are printed, because printing the neighbour
	 * nodes themselves would loop forever.
	 *
	 * @return a description of this node, for example
	 *         {@code Node element: B, predecessor: A, successor: C}
	 */
	@Override
	public String toString() {
		String predElement;
		if (pred == null) {
			predElement = "null";
		} else {
			predElement = pred.getElement();
		}

		String succElement;
		if (succ == null) {
			succElement = "null";
		} else {
			succElement = succ.getElement();
		}

		return "Node element: " + this.element + ", predecessor:" + predElement + ", successor: " + succElement;
	}

}