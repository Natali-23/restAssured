package base;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import endpoints.EndPoints;
import org.junit.jupiter.api.Test;
import org.test.java.User;
import specs.SpecBuilder;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static specs.SpecBuilder.getRequestSpec;
import static specs.SpecBuilder.getResponseSpec;


public class BaseRestTest {
    ObjectMapper mapper = new ObjectMapper();

    @Test
    public void findAllPets() {
        given()
                .spec(getRequestSpec())
                .when().get("pet/findByStatus?status=available")
                .then().body("name", hasItem("test"))
                .spec(getResponseSpec());
        //hiss
    }


    @Test
    public void postRequest() throws JsonProcessingException {
        User user = new User(0, "username", "firstname", "lastname", "email", "password", "phone", "userStatus");


//        String json = """
//                {
//                  "id": 0,
//                  "username": "string",
//                  "firstName": "string",
//                  "lastName": "string",
//                  "email": "string",
//                  "password": "string",
//                  "phone": "string",
//                  "userStatus": 0
//                }
//                """;


        System.out.println(mapper.writeValueAsString(user));
        given()
                .body(mapper.writeValueAsString(user))
                .when()
                //         .post(EndPoints.BASE_URL + "/user")
                .then()
                .statusCode(200)
                .body("code", equalTo(200));
    }

    @Test
    public void deleteUser() {
        given()
                .when()
                .delete("/store/order/1")
                .then()
                //            .log().all()
                .statusCode(404);
    }


    // далее дз
    @Test
    public void getPetById() {
        int petId = 1;

        given().spec(getRequestSpec())
                .pathParam("petId", petId)
                .when()
                .get(EndPoints.PET_ID)
                .then()
                .statusCode(200)
                .body("status", equalTo("available"))
                .body("name", equalTo("doggie"));
    }

    @Test
    public void postPet() {
        int id = 99999;
        Map<String, Object> category = new HashMap<>();
        category.put("id", 1);
        category.put("name", "Dogs");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", id);
        requestBody.put("category", category);

        given()
                .spec(getRequestSpec())
                .body(requestBody)
                .when()
                .post(EndPoints.PET)
                .then()
                .statusCode(200)
                .body("id", equalTo(99999));
    }

    @Test
    public void updatePet() {
        int id = 99999;

        Map<String, Object> category = new HashMap<>();
        category.put("id", 1);
        category.put("name", "Dogs");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", id);
        requestBody.put("name", "UpdatedPet");
        requestBody.put("category", category);
        requestBody.put("status", "sold");

//        Pet body = Pet.builder()
//                .id(99999)
//                .name("Buddy")
//                .status("available")
//                .build();

        given()
                .spec(getRequestSpec())
                .body(requestBody)
                .when().put(EndPoints.PET)
                .then()
                .statusCode(200)
                .body("id", equalTo(id))
                .body("name", equalTo("UpdatedPet"))
                .body("status", equalTo("sold"));

        given()
                .spec(getRequestSpec())
                .pathParam("petId", id)
                .when()
                .get(EndPoints.PET_ID)
                .then()
                .statusCode(200)
                .body("status", equalTo("sold"));
    }

    @Test
    public void deletePet() {
        int id = 99999;
//создали hashmap  питомцем
        Map<String, Object> category = new HashMap<>();
        category.put("id", 1);
        category.put("name", "Dogs");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", id);
        requestBody.put("name", "UpdatedPet");
        requestBody.put("category", category);
        requestBody.put("status", "sold");
//создали запрос с питомцем
        given()
                .spec(getRequestSpec())
                .body(requestBody)
                .when()
                .post(EndPoints.PET)
                .then()
                .statusCode(200)
                .body("id", equalTo(99999));
//удалили питомца
        given().spec(getRequestSpec())
                .pathParam("petId", id)
                .when()
                .delete(EndPoints.PET_ID)
                .then()
                .statusCode(200);

        //проверили, что удалили питомца
        given()
                .spec(getRequestSpec())
                .pathParam("petId", id)
                .when()
                .get(EndPoints.PET_ID)
                .then()
                .statusCode(404);
    }


}
