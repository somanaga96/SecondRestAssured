package org.Excel;

import com.codoid.products.exception.FilloException;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utilities.ExcelUtility;

import java.util.List;
import java.util.Map;

public class Main {
    @Test(priority = 1)
    public void getAllObjects() throws JsonProcessingException, FilloException {
        List<Map<String, String>> stringStringMap = ExcelUtility.readExcel();
        System.out.println(stringStringMap);
        int i = 1;
        for (Map<String, String> val : stringStringMap) {
            Course course = new Course(i, val.get("Name"),Double.parseDouble(val.get("Price")) );
            Response response = RestAssured
                    .given().log().all()
                    .body(course)
                    .contentType("application/json")
                    .baseUri("https://muydbxjyi1.execute-api.ap-south-1.amazonaws.com/firstStage/courses")
                    .post();
            System.out.println(response.getBody().asPrettyString());
        }
    }

}
