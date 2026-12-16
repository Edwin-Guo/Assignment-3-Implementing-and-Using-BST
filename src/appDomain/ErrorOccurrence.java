package appDomain;

import java.io.Serializable;

/**
 * 
 * ErrorOccurrence 
 * @author Adrianne Shean Pacifico
 */
public class ErrorOccurrence implements Serializable {
    private static final long serialVersionUID = 1L;

    // stores the location of the error
    private String file;
    private int line;

    /**
     * creates an error occurrence with its file name and line number
     * @param file the name of the log file
     * @param line the line number of the error
     */
    public ErrorOccurrence(String file, int line) {
        this.file = file;
        this.line = line;
    }

    /**
     * returns the name of the log file
     * @return the file name
     */
    public String getFileName() {
        return file;
    }

    /**
     * returns the line number of the error
     * @return the line number
     */
    public int getLineNumber() {
        return line;
    }
}