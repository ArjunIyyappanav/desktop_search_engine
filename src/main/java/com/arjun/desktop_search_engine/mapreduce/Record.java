package com.arjun.desktop_search_engine.mapreduce;
import java.util.Objects;

public class Record {
    private final String filename;
    private final Integer lineNumber;
    private final String content;
    
    public Record(String filename, Integer lineNumber, String content) {
        this.filename = Objects.requireNonNull(filename);
        this.lineNumber = Objects.requireNonNull(lineNumber);
        this.content = Objects.requireNonNull(content);
    }

    public String getFilename() {
        return filename;
    }   
    public int getLineNumber() {
        return lineNumber;
    }   
    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "Record{" +
                "filename='" + filename + '\'' +
                ", lineNumber=" + lineNumber +
                ", content='" + content + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Record record = (Record) o;

        if (!filename.equals(record.filename)) return false;
        if (!lineNumber.equals(record.lineNumber)) return false;
        return content.equals(record.content);
    }

    @Override
    public int hashCode() {
        int result = filename.hashCode();
        result = 31 * result + lineNumber.hashCode();
        result = 31 * result + content.hashCode();
        return result;
    }
}
