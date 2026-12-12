package appDomain;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import implementations.BSTree;

public class AppDriver {
	public static void main(String[] args) {
		String inputFile = null;
		String printType = null;
		String outputFile = null;
		BSTree bstree = new BSTree();
		utilities.Iterator it = null;
		if (args.length < 2 || args.length > 3) {
			System.out.println("Insufficient parameter count provided for the program to run smoothly.");
			System.out.println("The following is required: '<input.txt> -pf/-pl/-po [-f<output.txt>]'");
			return;
		} else {
			inputFile = args[0];
			printType = args[1].toLowerCase();
			if (args.length == 3) {
				if (!args[2].toLowerCase().startsWith("-f") || args[2].length() == 2) {
					System.out.println("Invalid output option" + args[2]);
					return;
				}
				outputFile = args[2].substring(2);
			}
			// Get tree :P
			switch (printType) {
				case "-pf":
					it = bstree.inorderIterator();
					break;
				case "-pl":
					it = bstree.preorderIterator();
					break;
				case "-po":
					it = bstree.postorderIterator();
					break;
				default:
					System.out.println("Invalid argument found for iterator type: " + printType);
					return;
			}
			if (outputFile != null) {
				try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))){ 
					while (it.hasNext()) {
						String code = it.next();
						// Something something
					}
				} catch (IOException e) {
					System.out.println("Error writing to file found " + e);
				}
			}
		}
	}
}
