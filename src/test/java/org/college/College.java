package org.college;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.ToString;

@ToString
public class College {
    @JsonProperty("id")
    private int id;
    private String collegeName;
    private int bookCount;
    private Library library;

    public College() {
    }

    public College(int id, String collegeName, int bookCount, Library library) {
        this.id = id;
        this.collegeName = collegeName;
        this.bookCount = bookCount;
        this.library = library;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public int getBookCount() {
        return bookCount;
    }

    public void setBookCount(int bookCount) {
        this.bookCount = bookCount;
    }

    public Library getLibrary() {
        return library;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }
}
