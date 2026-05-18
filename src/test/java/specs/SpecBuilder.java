package specs;

import endpoints.EndPoints;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;
import io.restassured.filter.log.LogDetail;

public class SpecBuilder {

    private SpecBuilder() {
    }


    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(EndPoints.BASE_URL)
                .addHeader("Authorization", "Bearer token123")
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    public static ResponseSpecification getResponseSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
    }
}


