package api.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import net.datafaker.Faker;

public class UserTests {
	
	Faker faker;
	User userpayload;
	
	@BeforeClass
	public void setUpdata()
	{
		faker=new Faker();
		userpayload=new User();
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUserName(faker.name().name());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.credentials().password(5,10,true,true,true));
		userpayload.setPhone(faker.phoneNumber().cellPhone());			
	}
	
	@Test(priority=1)
	public void createUser()
	{
		UserEndPoints.createUser(userpayload).then().log().all().assertThat().statusCode(200);
		System.out.println(this.userpayload.getUserName());
	}
	
	@Test(priority=2)
	public void getUser()
	{
		//System.out.println(this.userpayload.getUserName());
		String username = this.userpayload.getUserName();
		System.out.println(username);
		UserEndPoints.getUser(username).then().log().all().assertThat().statusCode(200);
	}
	
	/*
	@Test(priority=3)
	public void updateUser()
	{
		UserEndPoints.updateUser(userpayload, this.userpayload.getUserName()).then().log().all().assertThat().statusCode(200);
	}
	
	@Test(priority=4)
	public void getUserAfterUpdate()
	{
		UserEndPoints.getUser(this.userpayload.getUserName()).then().log().all().assertThat().statusCode(200);
	}
	
	@Test(priority=5)
	public void deleteUser()
	{
		UserEndPoints.deleteUser(this.userpayload.getUserName()).then().log().all().assertThat().statusCode(200);
	}
	
	@Test(priority=6)
	public void getUserAfterDelete()
	{
		UserEndPoints.getUser(this.userpayload.getUserName()).then().log().all().assertThat().statusCode(200);
	}
	
	*/
	

}
