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
	public static void main(String[] args) {
		String inputFile = null;
		String printType = null;
		String outputFile = null;
		BSTree tree = null;
		utilities.Iterator it = null;
		if (args.length < 2 || args.length > 3) {
			System.out.println("Insufficient parameter count provided for the program to run smoothly.");
			System.out.println("The following is required: '<input.txt> -pf/-pl/-po [-f<output.txt>]'");
			return;
		} else {
			inputFile = args[0];
			printType = args[1].toLowerCase();
			if ( !printType.equals("-pf") && !printType.equals("-pl") && !printType.equals("-po")) {
				System.out.println("Invalid Print Type, it should be either \"-pf\", \"-pl\" or \"-po\".");
				return;
			}
			
			if (args.length == 3) {
				if (!args[2].toLowerCase().startsWith("-f") || args[2].length() == 2) {
					System.out.println("Invalid output option" + args[2]);
					return;
				}
				outputFile = args[2].substring(2);
			}
			
			try {
				tree = Repository.load();
				LogReader.readLog(inputFile, tree);
				Repository.save(tree);
			} catch  (FileNotFoundException e){
				System.out.println("Specified input file was not found. Please check file path.");
				return;
			} catch  (IOException | ClassNotFoundException e){
				System.out.println("Error: " + e);
				return;
			}
			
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
			
			BufferedWriter writer = null;
			try {
				if (outputFile != null) {					
					writer = new BufferedWriter(new FileWriter(outputFile)); 
				}
				while (it.hasNext()) {
					String codeMessage = "";
					String code = it.next();
					codeMessage += code + " -> ";
					BSTreeNode node = tree.search(code);
					ArrayList<ErrorOccurrence> occurences = node.getOccurrences();
					LinkedHashMap<String, ArrayList<Integer>> linesByFile = new LinkedHashMap<>();
					for (ErrorOccurrence occurence: occurences) {
						if (!linesByFile.containsKey(occurence.getFileName())) {
							linesByFile.put(occurence.getFileName(), new ArrayList<>());
						}
						linesByFile.get(occurence.getFileName()).add(occurence.getLineNumber());
					}
					
					boolean first = true;
					for (String key: linesByFile.keySet()) { 
						if (!first) {
							codeMessage += ", ";
						}
						first = false;
						codeMessage += key;					
						if (printType.equals("-pl") || printType.equals("-po")) {
							codeMessage +=  ": " + linesByFile.get(key);
						}
					}
					
					if (printType.equals("-po")) {
						codeMessage += " |  Frequency: " + occurences.size();
					}
					if (writer != null) {
						writer.write(codeMessage + "\n");
					} else {
						System.out.println(codeMessage);
					}
				}
				
				if (writer != null) {					
					writer.close();
				}
			} catch (IOException e) {
					System.out.println("Error writing to file found " + e);
				}
		} 
	}
}
