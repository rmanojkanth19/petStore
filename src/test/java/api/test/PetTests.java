package api.test;

import java.util.List;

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
	
	@Test
	public void createPet()
	{
		PetEndPoints.addAPet(petPayload).then().log().all().assertThat().statusCode(200);
	}
	

}
