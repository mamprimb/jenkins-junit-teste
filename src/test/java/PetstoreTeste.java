import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetstoreTeste {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @Test
    void testGetPetsByStatus() {
        given()
                .param("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    void testGetPetById() {
        given()
                .when()
                .get("/pet/1")
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    void testGetInventory() {
        given()
                .when()
                .get("/store/inventory")
                .then()
                .statusCode(200);
    }
}