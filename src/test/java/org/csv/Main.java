package org.csv;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

import static org.csv.CSVMapper.setCourse;

public class Main {
    @Test(priority = 1)
    public void getAllCourses() {
        List<Course> mapper = MapQuestionSetCSVData.read("./Course.csv");
        mapper.forEach(courses -> {
                    setCourse(courses.toBuilder().build());
                    if (courses.getRun().equalsIgnoreCase("Yes")) {
                        System.out.println("CSV :" + courses);
                        Response response = RestAssured
                                .given().log().all()
                                .body(courses)
                                .contentType("application/json")
                                .baseUri("https://muydbxjyi1.execute-api.ap-south-1.amazonaws.com/firstStage/courses")
                                .post();
                        System.out.println(response.asPrettyString());
                    }
                }
        );
    }


}
