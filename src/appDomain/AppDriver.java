package appDomain;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import implementations.BSTree;
import implementations.BSTreeNode;

public class AppDriver {
	/**
	 * The main is entry point of the application
	 * 
	 * @param args Input used to control the execution
	 */
	public static void main(String[] args) {
		/**
		 * inputFile - The input file provided by the args
		 * printType - The iterator method that gets used when printing provided by the args
		 * outputFile - The output file provided by the args
		 * tree - The loaded BSTree from repository.ser
		 * it - The iterator
		 */
		String inputFile = null;
		String printType = null;
		String outputFile = null;
		BSTree tree = null;
		utilities.Iterator it = null;
		// Checks to see if the argument length is 2 or 3
		if (args.length < 2 || args.length > 3) {
			System.out.println("Insufficient parameter count provided for the program to run smoothly.");
			System.out.println("The following is required: '<input.txt> -pf/-pl/-po [-f<output.txt>]'");
			return;
		} else {
			// Assigns the intial arguments 
			inputFile = args[0];
			printType = args[1].toLowerCase();
			// Checks to see if the printType was a valid choice
			if ( !printType.equals("-pf") && !printType.equals("-pl") && !printType.equals("-po")) {
				System.out.println("Invalid Print Type, it should be either \"-pf\", \"-pl\" or \"-po\".");
				return;
			}
			// Checks to see if there's a third argument
			if (args.length == 3) {
				// Checks if there's proper formatting and takes the filepath after the -f, otherwise error messaage
				if (!args[2].toLowerCase().startsWith("-f") || args[2].length() == 2) {
					System.out.println("Invalid output option" + args[2]);
					return;
				}
				outputFile = args[2].substring(2);
			}
			// Tries to load the tree from prior repository
			try {
				// Loads the repository if found
				tree = Repository.load();
				// Reads the input file and adds to the tree
				LogReader.readLog(inputFile, tree);
				// Saves the repository from the read tree
				Repository.save(tree);
			} catch  (FileNotFoundException e){
				System.out.println("Specified input file was not found. Please check file path.");
				return;
			} catch (ClassNotFoundException e){
				System.out.println("Class not found " + e);
			} catch  (IOException e ){
				System.out.println("Error: " + e);
				return;
			}
			// Assigns the iterator depending on the printType
			switch (printType) {
				case "-pf":
					it = tree.inorderIterator();
					break;
				case "-pl":
					it = tree.preorderIterator();
					break;
				case "-po":
					it = tree.postorderIterator();
					break;
			}
			// Initiates the writer variable, to check for null when not used
			BufferedWriter writer = null;
			// Tries to create the writer or print the errors
			try {
				// If third option was fulfilled initiates the writer
				if (outputFile != null) {					
					writer = new BufferedWriter(new FileWriter(outputFile)); 
				}
				// Goes through each element in the tree using the associated iterator
				while (it.hasNext()) {
					// Message that gets printed/written 
					String codeMessage = "";
					// The string of the code
					String code = it.next();
					codeMessage += code + " -> ";
					// Finds the associated node based on the code
					BSTreeNode node = tree.search(code);
					// Gets the error occurences of the node
					ArrayList<ErrorOccurrence> occurences = node.getOccurrences();
					// Creates a LinkedHashMap to store the line numbers associated to the error, using the error code as the key
					LinkedHashMap<String, ArrayList<Integer>> linesByFile = new LinkedHashMap<>();
					// Runs for every occurence
					for (ErrorOccurrence occurence: occurences) {
						// Checks to see if the key exists or not, if it doesn't creates it with an associated arraylist
						if (!linesByFile.containsKey(occurence.getFileName())) {
							linesByFile.put(occurence.getFileName(), new ArrayList<>());
						}
						// Adds the line number to the associated occurence's arraylist
						linesByFile.get(occurence.getFileName()).add(occurence.getLineNumber());
					}
					boolean first = true;
					for (String key: linesByFile.keySet()) { 
						// Adds a comma when it's not the first file 
						if (!first) {
							codeMessage += ", ";
						}
						first = false;
						// Adds the file name/key to the line
						codeMessage += key;
						// Adds the line number arraylist if printType matches "-pl" or "-po"
						if (printType.equals("-pl") || printType.equals("-po")) {
							codeMessage +=  ": " + linesByFile.get(key);
						}
					}
					// Adds the number of occurences for error if printType is "-po"
					if (printType.equals("-po")) {
						codeMessage += " |  Frequency: " + occurences.size();
					}
					// If the writer is not null, writes error lines to the file
					if (writer != null) {
						writer.write(codeMessage + "\n");
					} else {
						// Prints out the codes and messages if not writing to a file
						System.out.println(codeMessage);
					}
				}
				// Closes the writer if it was open
				if (writer != null) {	
					writer.close();
					// Prints out useful message to indicate it was successfully ran
					System.out.println("Messages written to " + outputFile);
				}
			} catch (IOException e) {
					System.out.println("Error writing to file found " + e);
				}
		} 
	}
}
