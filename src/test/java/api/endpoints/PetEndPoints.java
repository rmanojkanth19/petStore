package api.endpoints;
import static io.restassured.RestAssured.*;

import api.payload.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndPoints {
	
	public static Response addAPet(Pet payload)
	{
		Response response = given().accept(ContentType.JSON).contentType(ContentType.JSON).body(payload)
				            .when().post(Route.addPetUrl);		
		return response;
	}
	
	public static Response getPetById(int petId)
	{
		Response response = given().pathParam("petId",petId)
				.accept(ContentType.JSON).contentType(ContentType.JSON)
				.when().get(Route.findPetById);
		return response;
	}
	
	public static Response updatePetById(int petId, String name,String status)
	{
		Response response = given().accept(ContentType.JSON).contentType(ContentType.URLENC)
				.pathParam("petId", petId)
				.formParam("name", name)
	            .formParam("status", status)
	            .when().post(Route.updatePetById);
		return response;
	}
	
	public static Response deletePetById(int petId)
	{
		Response response = given().pathParam("petId",petId)
				.accept(ContentType.JSON).contentType(ContentType.JSON)
				.when().delete(Route.deletePetById);
		return response;
	}

}
