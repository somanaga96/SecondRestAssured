package org.csv;

import lombok.Getter;

public class CSVMapper {


    @Getter
    private static Course course;

    public static void setCourse(Course c) {
        CSVMapper.course = c;

    }
}