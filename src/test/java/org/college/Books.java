package org.college;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.ToString;

@ToString
public class Books {
    @JsonProperty("id")
    private int bookId;
    private boolean status;
    private String bookName;
    public Books() {

    }
    public Books(int bookId, boolean status, String bookName) {
        this.bookId = bookId;
        this.status = status;
        this.bookName = bookName;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }
}
