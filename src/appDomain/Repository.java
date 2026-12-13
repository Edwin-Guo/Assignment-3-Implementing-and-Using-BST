package appDomain;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

import implementations.BSTree;

public class Repository {
    private static final String FILE = "repository.ser";

    public static void save(BSTree tree) throws IOException {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE));
            
            out.writeObject(tree);
            out.close();
        }
        catch(IOException e) {
            System.out.println("Error saving repository");
            throw e;
        }
    }

    public static BSTree load() throws IOException, ClassNotFoundException {
        File file = new File(FILE);

        if (!file.exists()) {
            return new BSTree();
        }

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));

            BSTree tree = (BSTree) in.readObject();

            in.close();

            return tree;
        }
        catch(IOException | ClassNotFoundException e) {
            System.out.println("Error loading repository");
            throw e;
        }
    }
}
