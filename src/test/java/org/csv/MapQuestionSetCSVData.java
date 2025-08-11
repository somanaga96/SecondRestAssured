package org.csv;

import org.apache.commons.csv.CSVRecord;

import java.util.ArrayList;
import java.util.List;

public class MapQuestionSetCSVData {
    public static List<Course> read(String csvPath) {
        List<Course> fields = new ArrayList<>();
        for (CSVRecord csvRecord : ReadCSVData.recordIterable(csvPath)) {
            fields.add(Course.builder()
                    .scenarioId(csvRecord.get("Scenario"))
                    .run(csvRecord.get("Run"))
                    .name(csvRecord.get("Name"))
                    .price(Double.parseDouble(csvRecord.get("Price")))
                    .build());
        }
        return fields;
    }
}
