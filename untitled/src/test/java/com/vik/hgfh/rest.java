package com.vik.hgfh;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.util.*;

import static com.google.common.collect.Range.greaterThan;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;

public class rest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://api.restful-api.dev/";
//        RestAssured.port = 443; // optional
//        RestAssured.basePath = "/v1";
    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty() {
        given()
                .log().uri()
                .when()
                .get("objects")
                .then()
                .log().body()
                .statusCode(200)
                .contentType(ContentType.JSON);
        //body("dt size", greaterThan(0));

    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty2() {
        Response res = given().log().uri().when().get("objects").then().statusCode(200).log().all().extract().response();
        JsonPath jp = new JsonPath(res.asString());
        int size = jp.getInt("data.size()");
        System.out.println(size);
        Assert.assertEquals(jp.getString("[0].id"), "1");
        List<String> dt = jp.getList("id");
        System.out.println(dt);
        List<String> dt1 = jp.getList("data.color");
        System.out.println(dt1);
    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty3() {
        Response res = given().log().uri().when().get("objects").then().statusCode(200)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json")).extract().response();
        ;
        Assert.assertEquals(res.asString(), "blue");
    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty4() {
        Response res = given().log().uri().when().get("objects").then().statusCode(200)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"))
                .extract().response();
        Assert.assertEquals(res.asString(), "blue");
    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty5() {
        File file = new File("src/test/resources/payload.json");

        given()
                .contentType(ContentType.JSON)
                .body(file)
                .when()
                .post("/users")
                .then()
                .statusCode(201);
    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty6() {

//        {
//            "data": {
//            "year": "2019",
//                    "price": 1849.99,
//                    "CPU model": "Intel Core i9",
//                    "Hard disk size": "1 TB"
//        },
//            "name": "Apple MacBook Pro 16"
//        }


//        HashMap<String,Object> gh = new HashMap<>();
//        gh.put("name","Apple MacBook Pro 16");
//        HashMap<String , Object> hj = new HashMap<>();
//        hj.put("year", "2019");
//        hj.put("price",1849.99);
//                hj.put("Hard disk size", "1 TB");
//        hj.put("CPU model", "Intel Core i9");
//        gh.put("data" , hj);
//
//        given().log().uri().when().body(gh).contentType(ContentType.JSON).log().all().post("objects").then().log().all().statusCode(200);

//        [
//        {
//            "id": "1",
//                "name": "Google Pixel 6 Pro",
//                "data": {
//            "color": "Cloudy White",
//                    "capacity": "128 GB"
//        }
//        },
//        {
//            "id": "2",
//                "name": "Apple iPhone 12 Mini, 256GB, Blue",
//                "data": null
//        },

        List<Object> lk = new ArrayList<>();
        HashMap<String, Object> hk = new HashMap<>();
        hk.put("id", "1");
        hk.put("name", "Google Pixel 6 Pro");
        HashMap<String, Object> hk1 = new HashMap<>();
        hk1.put("color", "Cloudy White");
        hk1.put("capacity", "128 GB");
        hk.put("data", hk1);

        HashMap<String, Object> hk2 = new HashMap<>();
        hk2.put("id", "1");
        hk2.put("name", "Google Pixel 6 Pro");
        HashMap<String, Object> hk3 = new HashMap<>();
        hk3.put("color", "Cloudy White");
        hk3.put("capacity", "128 GB");
        hk2.put("data", hk3);

        lk.add(hk);
        lk.add(hk2);

        given().log().uri().when().body(lk).contentType(ContentType.JSON).log().all().post("objects").then().log().all();


    }


    @Test
    public void getUsers_shouldReturn200_andListNotEmpty7() {
        given().log().uri().when().pathParams("User", "objects").get("{User}").then().log().all();

    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty8() {
        Response response = given().log().uri().when().pathParams("users", "objects")
                .queryParam("id", "3").queryParam("id", "5")
                .get("{users}").then().log().all().extract().response();
        JsonPath js = new JsonPath(response.asString());
        List<String> lm = js.getList("data.color");
        System.out.println(lm);
    }

    @Test
    public void getUsers_shouldReturn200_andListNotEmpty9() {
        given().header("rfr", "frfrf").header("rgfrgr", "rgrg");

    }
}