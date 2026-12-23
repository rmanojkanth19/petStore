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
	
	@Test
	public void createUser()
	{
		UserEndPoints.createUser(userpayload).then().log().all().assertThat().statusCode(200);
	}
	

}
