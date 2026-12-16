package appDomain;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

import implementations.BSTree;
import implementations.BSTreeNode;

/**
 * 
 * LogReader
 */
public class LogReader {

    /**
     * reads the log file and records each error occurrence
     * @param path the path of the log file
     * @param tree the binary search tree
     * @throws IOException if a file-related error occurs
     */
    public static void readLog(String path, BSTree tree) throws IOException {
        File file = new File(path);

        // retrieves the name of the log file
        String fileName = file.getName();

        try {
            // opens the file for reading
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            int lineNumber = 0;

            // reads the file one line at a time
            while ((line = reader.readLine()) != null) {
                lineNumber++;

                //skips the empty or blank lines
                if (line.isBlank()) {
                    continue;
                }

                // this extracts the error code from the first word
                String[] words = line.trim().split(" ");
                String code = words[0];
                
                // creates the metadata for the error occurrence
                ErrorOccurrence error = new ErrorOccurrence(fileName, lineNumber);

                // Adds the code to the tree if it isn't already there
                tree.add(code);
                // Finds the node for this code
                BSTreeNode node = tree.search(code);
                // Adds the file name and line number associated with that code
                node.addOccurrence(error);
            }

            // closes the reader after processing the file
            reader.close();
        }
        catch(IOException e) {
            // displays an error messsage if the file cannot be read
            System.out.println("Error reading file: " + e.getMessage());

            // passes the exception
            throw e;
        }
    }
}
