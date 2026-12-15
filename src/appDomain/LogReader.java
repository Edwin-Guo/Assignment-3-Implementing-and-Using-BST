package appDomain;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

import implementations.BSTree;
import implementations.BSTreeNode;

public class LogReader {
    public static void readLog(String path, BSTree tree) throws IOException {
        File file = new File(path);
        String fileName = file.getName();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                String[] words = line.trim().split(" ");
                String code = words[0];
                
                ErrorOccurrence error = new ErrorOccurrence(fileName, lineNumber);
//                System.out.println(code + " " + error.getFileName() + " " + error.getLineNumber());
                // Adds the code to the tree if it isn't already there
                tree.add(code);
                // Finds the node for this code
                BSTreeNode node = tree.search(code);
                // Adds the file name and line number associated with that code
                node.addOccurrence(error);
            }

            reader.close();
        }
        catch(IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
