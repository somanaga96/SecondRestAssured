package org.college;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.ToString;

import java.util.List;
@ToString
public class Library {
    @JsonProperty("id")
    private int libraryId;
    private String libraryName; // 🔥 Add this field
    private List<Books> books;

    public Library() {
    }

    public Library(int libraryId, String libraryName, List<Books> books) {
        this.libraryId = libraryId;
        this.libraryName = libraryName;
        this.books = books;
    }

    public int getLibraryId() {
        return libraryId;
    }

    public void setLibraryId(int libraryId) {
        this.libraryId = libraryId;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }

    public List<Books> getBooks() {
        return books;
    }

    public void setBooks(List<Books> books) {
        this.books = books;
    }
}
