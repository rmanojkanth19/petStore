package api.endpoints;
import static io.restassured.RestAssured.*;

import api.payload.User;
import io.restassured.response.*;

import io.restassured.http.ContentType;
public class UserEndPoints {

    public static Response createUser(User payload)
    {
    	Response response = given().contentType(ContentType.JSON)
    	.accept(ContentType.JSON)
    	.body(payload)
    	.when().post(Route.createUser);
    	
    	return response;        
    }
    
    public static Response getUser(String username)
    {
    	Response response = given().pathParam("username",username)
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
    	    	.when().get(Route.getUser);    	    	
    	    	return response; 
    }
    
    public static Response updateUser(User payload, String username)
    {
    	Response response = given().contentType(ContentType.JSON)
    	    	.accept(ContentType.JSON)
    	    	.pathParam("username", username)
    	    	.body(payload)
    	    	.when().put(Route.updateUser);    	    	
    	    	return response;
    }
    
    public static Response deleteUser(String username)
    {
    	Response response = given().pathParam("username",username)
    	    	.when().delete(Route.deleteUser);    	    	
    	    	return response; 
    }

}
