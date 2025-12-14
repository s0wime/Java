import java.util.*;

public class BalancedSet<E extends Comparable<? super E>> implements Set<E> {

    /**
     * Internal node class representing a node in the AVL tree.
     * Each node contains a value, references to left and right children,
     * and a height value used for balancing.
     */
    private class AVLNode {
        E value;
        AVLNode left;
        AVLNode right;
        int height;

        /**
         * Constructs a new AVL node with the specified value.
         *
         * @param value the value to store in this node
         */
        AVLNode(E value) {
            this.value = value;
            this.height = 1;
            this.left = null;
            this.right = null;
        }
    }

    private AVLNode root;
    private int size;

    /**
     * Constructs an empty BalancedSet.
     * This is the default constructor that creates a set with no elements.
     */
    public BalancedSet() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Constructs a BalancedSet containing a single element.
     *
     * @param element the single element to be added to this set
     * @throws IllegalArgumentException if the element is null
     */
    public BalancedSet(E element) {
        this();
        if (element == null) {
            throw new IllegalArgumentException("BalancedSet does not permit null elements");
        }
        add(element);
    }

    /**
     * Constructs a BalancedSet containing the elements in the specified collection.
     * If the collection contains duplicate elements, only one instance of each
     * unique element will be added to the set.
     *
     * @param collection the collection whose elements are to be placed into this set
     * @throws IllegalArgumentException if the collection is null or contains null elements
     */
    public BalancedSet(Collection<? extends E> collection) {
        this();
        if (collection == null) {
            throw new IllegalArgumentException("Collection cannot be null");
        }
        for (E element : collection) {
            if (element == null) {
                throw new IllegalArgumentException("BalancedSet does not permit null elements");
            }
            add(element);
        }
    }

    /**
     * Returns the height of the specified node.
     * The height of a null node is 0.
     *
     * @param node the node whose height to return
     * @return the height of the node, or 0 if the node is null
     */
    private int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    /**
     * Updates the height of the specified node based on the heights of its children.
     *
     * @param node the node whose height to update
     */
    private void updateHeight(AVLNode node) {
        if (node != null) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
        }
    }

    /**
     * Calculates the balance factor of the specified node.
     * The balance factor is the difference between the heights of the left and right subtrees.
     *
     * @param node the node whose balance factor to calculate
     * @return the balance factor (left height - right height), or 0 if the node is null
     */
    private int getBalance(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    /**
     * Performs a right rotation on the specified node.
     * Used to balance the tree when the left subtree is too tall.
     *
     * @param y the node to rotate
     * @return the new root of the rotated subtree
     */
    private AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    /**
     * Performs a left rotation on the specified node.
     * Used to balance the tree when the right subtree is too tall.
     *
     * @param x the node to rotate
     * @return the new root of the rotated subtree
     */
    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        y.left = x;
        x.right = T2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    /**
     * Balances the tree at the specified node by performing rotations if necessary.
     *
     * @param node the node to balance
     * @return the new root of the balanced subtree
     */
    private AVLNode balance(AVLNode node) {
        if (node == null) {
            return null;
        }

        updateHeight(node);
        int balance = getBalance(node);

        // Left-Left case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }

        // Left-Right case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right-Right case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }

        // Right-Left case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    /**
     * Adds the specified element to this set if it is not already present.
     * If this set already contains the element, the call leaves the set unchanged.
     *
     * @param element element to be added to this set
     * @return true if this set did not already contain the specified element
     * @throws IllegalArgumentException if the element is null
     */
    @Override
    public boolean add(E element) {
        if (element == null) {
            throw new IllegalArgumentException("BalancedSet does not permit null elements");
        }

        int oldSize = size;
        root = addRecursive(root, element);
        return size > oldSize;
    }

    /**
     * Recursively adds an element to the AVL tree and balances the tree.
     *
     * @param node the current node in the recursion
     * @param element the element to add
     * @return the root of the modified subtree
     */
    private AVLNode addRecursive(AVLNode node, E element) {
        if (node == null) {
            size++;
            return new AVLNode(element);
        }

        int cmp = element.compareTo(node.value);

        if (cmp < 0) {
            node.left = addRecursive(node.left, element);
        } else if (cmp > 0) {
            node.right = addRecursive(node.right, element);
        } else {
            // Element already exists, do not add
            return node;
        }

        return balance(node);
    }

    /**
     * Removes the specified element from this set if it is present.
     *
     * @param o object to be removed from this set, if present
     * @return true if this set contained the specified element
     * @throws ClassCastException if the object cannot be compared with elements in the set
     */
    @Override
    @SuppressWarnings("unchecked")
    public boolean remove(Object o) {
        if (o == null) {
            return false;
        }

        try {
            E element = (E) o;
            int oldSize = size;
            root = removeRecursive(root, element);
            return size < oldSize;
        } catch (ClassCastException e) {
            return false;
        }
    }

    /**
     * Recursively removes an element from the AVL tree and balances the tree.
     *
     * @param node the current node in the recursion
     * @param element the element to remove
     * @return the root of the modified subtree
     */
    private AVLNode removeRecursive(AVLNode node, E element) {
        if (node == null) {
            return null;
        }

        int cmp = element.compareTo(node.value);

        if (cmp < 0) {
            node.left = removeRecursive(node.left, element);
        } else if (cmp > 0) {
            node.right = removeRecursive(node.right, element);
        } else {
            size--;

            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }

            AVLNode successor = findMin(node.right);
            node.value = successor.value;
            node.right = removeRecursive(node.right, successor.value);
            size++;
        }

        return balance(node);
    }

    /**
     * Finds the node with the minimum value in the subtree rooted at the specified node.
     *
     * @param node the root of the subtree
     * @return the node with the minimum value
     */
    private AVLNode findMin(AVLNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /**
     * Returns true if this set contains the specified element.
     *
     * @param o element whose presence in this set is to be tested
     * @return true if this set contains the specified element
     * @throws ClassCastException if the object cannot be compared with elements in the set
     */
    @Override
    @SuppressWarnings("unchecked")
    public boolean contains(Object o) {
        if (o == null) {
            return false;
        }

        try {
            E element = (E) o;
            return containsRecursive(root, element);
        } catch (ClassCastException e) {
            return false;
        }
    }

    /**
     * Recursively searches for an element in the AVL tree.
     *
     * @param node the current node in the recursion
     * @param element the element to search for
     * @return true if the element is found, false otherwise
     */
    private boolean containsRecursive(AVLNode node, E element) {
        if (node == null) {
            return false;
        }

        int cmp = element.compareTo(node.value);

        if (cmp < 0) {
            return containsRecursive(node.left, element);
        } else if (cmp > 0) {
            return containsRecursive(node.right, element);
        } else {
            return true;
        }
    }

    /**
     * Returns the number of elements in this set.
     *
     * @return the number of elements in this set
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns true if this set contains no elements.
     *
     * @return true if this set contains no elements
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Removes all elements from this set.
     * The set will be empty after this call returns.
     */
    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Returns an iterator over the elements in this set in ascending order.
     *
     * @return an iterator over the elements in this set in ascending order
     */
    @Override
    public Iterator<E> iterator() {
        List<E> elements = new ArrayList<>();
        inorderTraversal(root, elements);
        return elements.iterator();
    }

    /**
     * Performs an inorder traversal of the tree, adding elements to the list.
     *
     * @param node the current node in the traversal
     * @param elements the list to add elements to
     */
    private void inorderTraversal(AVLNode node, List<E> elements) {
        if (node != null) {
            inorderTraversal(node.left, elements);
            elements.add(node.value);
            inorderTraversal(node.right, elements);
        }
    }

    /**
     * Returns an array containing all of the elements in this set.
     *
     * @return an array containing all of the elements in this set
     */
    @Override
    public Object[] toArray() {
        Object[] array = new Object[size];
        List<E> elements = new ArrayList<>();
        inorderTraversal(root, elements);
        return elements.toArray(array);
    }

    /**
     * Returns an array containing all of the elements in this set;
     * the runtime type of the returned array is that of the specified array.
     *
     * @param a the array into which the elements of this set are to be stored
     * @param <T> the runtime type of the array to contain the collection
     * @return an array containing all of the elements in this set
     * @throws ArrayStoreException if the runtime type of the specified array
     *         is not a supertype of the runtime type of every element in this set
     */
    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        List<E> elements = new ArrayList<>();
        inorderTraversal(root, elements);

        if (a.length < size) {
            return (T[]) elements.toArray((Object[]) java.lang.reflect.Array.newInstance(
                    a.getClass().getComponentType(), size));
        }

        System.arraycopy(elements.toArray(), 0, a, 0, size);

        if (a.length > size) {
            a[size] = null;
        }

        return a;
    }

    /**
     * Returns true if this set contains all of the elements in the specified collection.
     *
     * @param c collection to be checked for containment in this set
     * @return true if this set contains all of the elements in the specified collection
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean containsAll(Collection<?> c) {
        if (c == null) {
            throw new NullPointerException("Collection cannot be null");
        }

        for (Object element : c) {
            if (!contains(element)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds all of the elements in the specified collection to this set.
     *
     * @param c collection containing elements to be added to this set
     * @return true if this set changed as a result of the call
     * @throws IllegalArgumentException if the collection contains null elements
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean addAll(Collection<? extends E> c) {
        if (c == null) {
            throw new NullPointerException("Collection cannot be null");
        }

        boolean modified = false;
        for (E element : c) {
            if (element == null) {
                throw new IllegalArgumentException("BalancedSet does not permit null elements");
            }
            if (add(element)) {
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Retains only the elements in this set that are contained in the specified collection.
     *
     * @param c collection containing elements to be retained in this set
     * @return true if this set changed as a result of the call
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean retainAll(Collection<?> c) {
        if (c == null) {
            throw new NullPointerException("Collection cannot be null");
        }

        boolean modified = false;
        Iterator<E> it = iterator();

        while (it.hasNext()) {
            E element = it.next();
            if (!c.contains(element)) {
                remove(element);
                modified = true;
            }
        }

        return modified;
    }

    /**
     * Removes from this set all of its elements that are contained in the specified collection.
     *
     * @param c collection containing elements to be removed from this set
     * @return true if this set changed as a result of the call
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean removeAll(Collection<?> c) {
        if (c == null) {
            throw new NullPointerException("Collection cannot be null");
        }

        boolean modified = false;
        for (Object element : c) {
            if (remove(element)) {
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Returns a string representation of this set.
     * The string representation consists of a list of the set's elements
     * in ascending order, enclosed in square brackets.
     *
     * @return a string representation of this set
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        Iterator<E> it = iterator();

        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }

    /**
     * Returns the height of the AVL tree.
     * This is useful for demonstrating the balanced nature of the tree.
     *
     * @return the height of the tree, or 0 if the tree is empty
     */
    public int getTreeHeight() {
        return height(root);
    }

    /**
     * Prints the tree structure in a hierarchical format for visualization.
     * This is a utility method for debugging and demonstration purposes.
     */
    public void printTree() {
        if (isEmpty()) {
            System.out.println("Tree is empty");
            return;
        }

        System.out.println("AVL Tree Structure (height = " + getTreeHeight() + "):");
        printTreeRecursive(root, "", true);
    }

    /**
     * Recursively prints the tree structure.
     *
     * @param node the current node
     * @param prefix the prefix for the current line
     * @param isTail whether this is the last child
     */
    private void printTreeRecursive(AVLNode node, String prefix, boolean isTail) {
        if (node == null) {
            return;
        }

        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.value +
                          " (h=" + node.height + ", b=" + getBalance(node) + ")");

        List<AVLNode> children = new ArrayList<>();
        if (node.left != null) children.add(node.left);
        if (node.right != null) children.add(node.right);

        for (int i = 0; i < children.size(); i++) {
            boolean isLeft = (i == 0 && node.left != null);
            AVLNode child = isLeft ? node.left : node.right;
            printTreeRecursive(child, prefix + (isTail ? "    " : "│   "),
                             i == children.size() - 1 || (i == 0 && node.right == null));
        }
    }
}
