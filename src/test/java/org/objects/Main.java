package org.objects;

import com.codoid.products.exception.FilloException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utilities.ExcelUtility;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Main {
    @Test(priority = 1)
    public void getAllObjects() throws JsonProcessingException, FilloException {
        List<Map<String, String>> stringStringMap = ExcelUtility.readExcel();
        System.out.println(stringStringMap);
//        for (Map<String, String> val : stringStringMap) {
////            Data data=new Data(val.get(""),val.get())
//            Obj obj = new Obj(val.get("Name"),new Data());
//            Response response = RestAssured
//                    .given().log().all()
//                    .body(obj)
//                    .baseUri("https://api.restful-api.dev")
//                    .post("/objects");
//        }


//        ObjectMapper mapper = new ObjectMapper();
//        Obj obj = mapper.readValue(response.getBody().asString(), Obj.class);
//        obj.getData().getCapacity();
////        Obj obj = mapper.readValue(response.getBody().asString(), new TypeReference<Obj>() {
////        });
////        Assert.assertEquals(obj.getId(), 200);
////        Assert.assertEquals(obj.getName(), "Google Pixel 6 Pro");
//
//
//        SoftAssert softAssert=new SoftAssert();
//        softAssert.assertEquals(obj.getId(), 200);
//        softAssert.assertEquals(obj.getName(), "Google Pixel 6 Pros");
//        softAssert.assertAll();
    }
}
