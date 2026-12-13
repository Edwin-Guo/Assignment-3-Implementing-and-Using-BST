package appDomain;

import java.io.Serializable;

public class ErrorOccurrence implements Serializable {
    private static final long serialVersionUID = 1L;

    private String file;
    private int line;

    public ErrorOccurrence(String file, int line) {
        this.file = file;
        this.line = line;
    }

    public String getFileName() {
        return file;
    }

    public int getLineNumber() {
        return line;
    }
}