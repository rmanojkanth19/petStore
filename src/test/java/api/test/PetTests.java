package api.test;

import java.util.ArrayList;
import java.util.List;

import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.PetEndPoints;
import api.payload.Category;
import api.payload.Pet;
import api.payload.Tags;
import net.datafaker.Faker;

public class PetTests {
	
	Faker faker;
	Pet petPayload;
	Logger logger = LogManager.getLogger(PetTests.class);
	
	@BeforeClass()
	public void setupData()
	{
		faker = new Faker();
		petPayload = new Pet();
		//set id
		petPayload.setId(faker.number().hashCode());
		//set Category
		//Create the Category class that holds the fields
		Category category =new Category();
		//Then set values for the fields in Category class
		category.setId(faker.number().hashCode());
		category.setName(faker.name().name());
		//set the category object with the field values to Category
		petPayload.setCategory(category);
		//set name 
		petPayload.setName(faker.name().name());
		//set url names
		petPayload.setPhotoUrls(List.of(faker.internet().url()));
		//To handle list of tags data first create a Tags Object
		Tags tags = new Tags();
		//Write setters for the fields of Tags class
		tags.setId(faker.number().hashCode());
		tags.setName(faker.name().name());
		//Create a setter for Tags and add the list of Tags
		petPayload.setTag(List.of(tags));
		//set status
		petPayload.setStatus(faker.database().sqlState());
	}
	
	@Test(priority = 1)
	public void createPet()
	{
		logger.info("Creating a pet");
		Response response = PetEndPoints.addAPet(petPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("Pet created successfully");
	}

	@Test(priority =2)
	public void getPet()
	{
		logger.info("searching for the pet with id");
		Response response = PetEndPoints.getPetById(this.petPayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("Pet found successfully");
	}
	
	
	@Test(priority=3)
	public void updatePet()
	{
		logger.info("Updating the pet");	
		
		petPayload.setName(faker.name().firstName());		
		petPayload.setStatus(faker.database().sqlState());
		Response response = PetEndPoints.updatePetById(petPayload.getId(),petPayload.getName(),petPayload.getStatus());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("updated pet");
	}

	@Test(priority = 4)
	public void deletePet()
	{
		logger.info("Delete a pet");
		Response response = PetEndPoints.deletePetById(this.petPayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("Pet deleted successfully");
	}
	
	@Test(priority =5)
	public void getPetAfterDelete()
	{
		logger.info("searching for the pet with id");
		Response response = PetEndPoints.getPetById(this.petPayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),404);
		logger.info("Pet found successfully");
	}


	

}
