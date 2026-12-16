package appDomain;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

import implementations.BSTree;

/**
 * 
 * Repository
 */
public class Repository {

    // defines the name of the repository file
    private static final String FILE = "repository.ser";

    /**
     * saves the binary search tree to the repository file
     * @param tree the binary search tree to save
     * @throws IOException if the repository cannot be saved
     */
    public static void save(BSTree tree) throws IOException {
        try {
            // opens the repository file for writing
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE));
            
            // writes the tree to the binary file
            out.writeObject(tree);

            // closes the output stream
            out.close();
        }
        catch(IOException e) {
            System.out.println("Error saving repository");

            // passes the IOException exception
            throw e;
        }
    }

    /**
     * loads the previous saved binary search tree
     * and creates a new tree if the repository doesnt exist
     * @return the loaded or newly created binary search tree
     * @throws IOException if the repository cannot be read
     * @throws ClassNotFoundException if the saved class cannot be found
     */
    public static BSTree load() throws IOException, ClassNotFoundException {
        File file = new File(FILE);

        // checks if the file exists
        if (!file.exists()) {
            return new BSTree();
        }

        try {
            //opens the repository file for reading
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));

            // restores the previously saved tree
            BSTree tree = (BSTree) in.readObject();

            // closes the input stream
            in.close();

            return tree;
        }
        catch(IOException | ClassNotFoundException e) {
            System.out.println("Error loading repository");
            // passes the exception
            throw e;
        }
    }
}
