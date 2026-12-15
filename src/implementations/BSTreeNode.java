
package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import appDomain.ErrorOccurrence;

/**
 * Represents a node in a Binary Search Tree.
 * Stores an error code, child nodes and error occurrences.
 */
public class BSTreeNode implements Serializable
{
    private static final long serialVersionUID = 1L;

    private String element;
    private BSTreeNode left, right;
    private ArrayList<ErrorOccurrence> occurrences;

    /**
     * Creates a new BST node.
     * @param element the element stored in the node
     */
    public BSTreeNode(String element)
    {
        this.element = element;
        this.left = null;
        this.right = null;
        this.occurrences = new ArrayList<>();
    }

    /**
     * Returns the element stored in the node.
     * @return the element
     */
    public String getElement()
    {
        return element;
    }

    /**
     * Updates the element stored in the node.
     * @param element the new element
     */
    public void setElement(String element)
    {
        this.element = element;
    }

    /**
     * Returns the left child.
     * @return the left child node
     */
    public BSTreeNode getLeft()
    {
        return left;
    }

    /**
     * Sets the left child.
     * @param left the left child node
     */
    public void setLeft(BSTreeNode left)
    {
        this.left = left;
    }

    /**
     * Returns the right child.
     * @return the right child node
     */
    public BSTreeNode getRight()
    {
        return right;
    }

    /**
     * Sets the right child.
     * @param right the right child node
     */
    public void setRight(BSTreeNode right)
    {
        this.right = right;
    }

    /**
     * Adds an error occurrence to the node.
     * @param occurrence the error occurrence
     */
    public void addOccurrence(ErrorOccurrence occurrence)
    {
        occurrences.add(occurrence);
    }

    /**
     * Returns all occurrences of the error.
     * @return list of error occurrences
     */
    public ArrayList<ErrorOccurrence> getOccurrences()
    {
        return occurrences;
    }
}
