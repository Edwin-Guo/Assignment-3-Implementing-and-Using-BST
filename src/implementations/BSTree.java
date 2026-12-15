package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import utilities.*;

/**
 * Implements a Binary Search Tree that stores String elements.
 * Supports insertion, searching, removal and tree traversals.
 */
public class BSTree implements BSTreeADT, Serializable
{
    private static final long serialVersionUID = 1L;

    private BSTreeNode root;
    private int size;

    /**
     * Returns the root node of the tree.
     * @return the root node
     * @throws NullPointerException if the tree is empty
     */
    @Override
    public BSTreeNode getRoot() throws NullPointerException
    {
        if (root == null)
        {
            throw new NullPointerException();
        }

        return root;
    }

    /**
     * Returns the height of the tree.
     * @return tree height
     */
    @Override
    public int getHeight()
    {
        return calculateHeight(root);
    }

    /**
     * Calculates the height of a subtree.
     * @param node current node
     * @return height of the subtree
     */
    private int calculateHeight(BSTreeNode node)
    {
        if (node == null)
        {
            return 0;
        }

        int leftHeight = calculateHeight(node.getLeft());
        int rightHeight = calculateHeight(node.getRight());

        return 1 + Math.max(leftHeight, rightHeight);
    }

    /**
     * Returns the number of nodes in the tree.
     * @return number of nodes
     */
    @Override
    public int size()
    {
        return size;
    }

    /**
     * Checks whether the tree is empty.
     * @return true if the tree is empty
     */
    @Override
    public boolean isEmpty()
    {
        return size == 0;
    }

    /**
     * Removes all nodes from the tree.
     */
    @Override
    public void clear()
    {
        root = null;
        size = 0;
    }

    /**
     * Checks whether an entry exists in the tree.
     * @param entry element to find
     * @return true if the entry exists
     * @throws NullPointerException if entry is null
     */
    @Override
    public boolean contains(String entry)
            throws NullPointerException
    {
        return search(entry) != null;
    }

    /**
     * Searches for an entry in the tree.
     * @param entry element to find
     * @return matching node or null if not found
     * @throws NullPointerException if entry is null
     */
    @Override
    public BSTreeNode search(String entry)
            throws NullPointerException
    {
        if (entry == null)
        {
            throw new NullPointerException();
        }

        BSTreeNode curr = root;

        while (curr != null)
        {
            int comparison = entry.compareTo(curr.getElement());

            if (comparison == 0)
            {
                return curr;
            }
            else if (comparison < 0)
            {
                curr = curr.getLeft();
            }
            else
            {
                curr = curr.getRight();
            }
        }

        return null;
    }

    /**
     * Adds a new entry to the tree.
     * Duplicate entries are not allowed.
     * @param newEntry element to add
     * @return true if successfully added
     * @throws NullPointerException if newEntry is null
     */
    @Override
    public boolean add(String newEntry)
            throws NullPointerException
    {
        if (newEntry == null)
        {
            throw new NullPointerException();
        }

        if (root == null)
        {
            root = new BSTreeNode(newEntry);
            size++;
            return true;
        }

        BSTreeNode curr = root;

        while (true)
        {
            int comparison =
                    newEntry.compareTo(curr.getElement());

            if (comparison == 0)
            {
                return false;
            }
            else if (comparison < 0)
            {
                if (curr.getLeft() == null)
                {
                    curr.setLeft(new BSTreeNode(newEntry));
                    size++;
                    return true;
                }

                curr = curr.getLeft();
            }
            else
            {
                if (curr.getRight() == null)
                {
                    curr.setRight(new BSTreeNode(newEntry));
                    size++;
                    return true;
                }

                curr = curr.getRight();
            }
        }
    }

    /**
     * Finds the smallest node in the tree.
     * @return smallest node or null if empty
     */
    @Override
    public BSTreeNode findMin()
    {
        if (root == null)
        {
            return null;
        }

        BSTreeNode curr = root;

        while (curr.getLeft() != null)
        {
            curr = curr.getLeft();
        }

        return curr;
    }

    /**
     * Finds the largest node in the tree.
     * @return largest node or null if empty
     */
    @Override
    public BSTreeNode findMax()
    {
        if (root == null)
        {
            return null;
        }

        BSTreeNode curr = root;

        while (curr.getRight() != null)
        {
            curr = curr.getRight();
        }

        return curr;
    }

    /**
     * Removes the smallest node from the tree.
     * @return removed node or null if empty
     */
    @Override
    public BSTreeNode removeMin()
    {
        if (root == null)
        {
            return null;
        }

        BSTreeNode curr = root;
        BSTreeNode parent = null;

        while (curr.getLeft() != null)
        {
            parent = curr;
            curr = curr.getLeft();
        }

        if (parent == null)
        {
            root = curr.getRight();
        }
        else
        {
            parent.setLeft(curr.getRight());
        }

        size--;
        curr.setRight(null);

        return curr;
    }

    /**
     * Removes the largest node from the tree.
     * @return removed node or null if empty
     */
    @Override
    public BSTreeNode removeMax()
    {
        if (root == null)
        {
            return null;
        }

        BSTreeNode curr = root;
        BSTreeNode parent = null;

        while (curr.getRight() != null)
        {
            parent = curr;
            curr = curr.getRight();
        }

        if (parent == null)
        {
            root = curr.getLeft();
        }
        else
        {
            parent.setRight(curr.getLeft());
        }

        size--;
        curr.setLeft(null);

        return curr;
    }

    /**
     * Creates an inorder iterator.
     * @return inorder iterator
     */
    @Override
    public Iterator inorderIterator()
    {
        ArrayList<String> elements = new ArrayList<>();
        inorder(root, elements);

        return new TreeIterator(elements);
    }

    /**
     * Traverses the tree in left, root, right order.
     * @param node current node
     * @param elements list of elements
     */
    private void inorder(BSTreeNode node,
                         ArrayList<String> elements)
    {
        if (node != null)
        {
            inorder(node.getLeft(), elements);
            elements.add(node.getElement());
            inorder(node.getRight(), elements);
        }
    }

    /**
     * Creates a preorder iterator.
     * @return preorder iterator
     */
    @Override
    public Iterator preorderIterator()
    {
        ArrayList<String> elements = new ArrayList<>();
        preorder(root, elements);

        return new TreeIterator(elements);
    }

    /**
     * Traverses the tree in root, left, right order.
     * @param node current node
     * @param elements list of elements
     */
    private void preorder(BSTreeNode node,
                          ArrayList<String> elements)
    {
        if (node != null)
        {
            elements.add(node.getElement());
            preorder(node.getLeft(), elements);
            preorder(node.getRight(), elements);
        }
    }

    /**
     * Creates a postorder iterator.
     * @return postorder iterator
     */
    @Override
    public Iterator postorderIterator()
    {
        ArrayList<String> elements = new ArrayList<>();
        postorder(root, elements);

        return new TreeIterator(elements);
    }

    /**
     * Traverses the tree in left, right, root order.
     * @param node current node
     * @param elements list of elements
     */
    private void postorder(BSTreeNode node,
                           ArrayList<String> elements)
    {
        if (node != null)
        {
            postorder(node.getLeft(), elements);
            postorder(node.getRight(), elements);
            elements.add(node.getElement());
        }
    }

    /**
     * Iterator used to return elements from a traversal.
     */
    private class TreeIterator implements Iterator
    {
        private ArrayList<String> elements;
        private int position;

        /**
         * Creates an iterator using a list of elements.
         * @param elements traversal elements
         */
        public TreeIterator(ArrayList<String> elements)
        {
            this.elements = elements;
            this.position = 0;
        }

        /**
         * Checks whether another element exists.
         * @return true if another element exists
         */
        @Override
        public boolean hasNext()
        {
            return position < elements.size();
        }

        /**
         * Returns the next element.
         * @return next element
         * @throws NoSuchElementException if no elements remain
         */
        @Override
        public String next()
        {
            if (!hasNext())
            {
                throw new NoSuchElementException();
            }

            return elements.get(position++);
        }
    }
}
