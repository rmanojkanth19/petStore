package api.test;

//import java.util.logging.LogManager;

import org.apache.logging.log4j.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;
import net.datafaker.Faker;

public class UserTests {
	
	Faker faker;
	User userpayload;
	
	public Logger logger = LogManager.getLogger(UserTests.class);
	
	
	@BeforeClass
	public void setUpdata()
	{
		faker=new Faker();
		userpayload=new User();
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().name());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.credentials().password(5,10,true,true,true));
		userpayload.setPhone(faker.phoneNumber().cellPhone());		
		
		
	}
	
	@Test(priority=1)
	public void createUser()
	{
		
		logger.info("*********User to be created*******");
		Response response = UserEndPoints.createUser(userpayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("*************User created***********");
	}
	
	@Test(priority=2)
	public void getUser()
	{
		System.out.println("Inside get user");
		Response response = UserEndPoints.getUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
	}
	

	@Test(priority=3)
	public void updateUser()
	{
		System.out.println("Inside update user");
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setPhone(faker.phoneNumber().phoneNumber());
		Response response = UserEndPoints.updateUser(userpayload, this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);

	}
	@Test(priority=4)
	public void getUserAfterUpdate()
	{
		System.out.println("Inside get user after update user");
		Response response = UserEndPoints.getUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);

	}
	
	@Test(priority=5)
	public void deleteUser()
	{
		System.out.println("Delete user");
		Response response = UserEndPoints.deleteUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
	}
	
	@Test(priority=6)
	public void getUserAfterDelete()
	{
		System.out.println("Inside get user after delete user");
		Response response = UserEndPoints.getUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),404);
	}
	

	

}
