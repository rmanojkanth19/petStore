package api.test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserDataDrivenTest {

    @Test(priority=1,dataProvider="Data", dataProviderClass= DataProviders.class)
    public void createUser(String userID, String username,String firstname,String lastname,String email, String password, String phoneNo)
    {
        User userpayload = new User();
        userpayload.setId(Integer.parseInt(userID));
        userpayload.setUsername(username);
        userpayload.setFirstName(firstname);
        userpayload.setLastName(lastname);
        userpayload.setEmail(email);
        userpayload.setPassword(password);
        userpayload.setPhone(phoneNo);

        Response response=UserEndPoints.createUser(userpayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(priority = 2, dataProvider="Username",dataProviderClass=DataProviders.class)
    public void getUser(String username)
    {
        Response response = UserEndPoints.getUser(username);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
    }



}
