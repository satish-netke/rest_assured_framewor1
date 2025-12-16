package api.test;
 
//import java.util.logging.LogManager;
 
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
 
import com.github.javafaker.Faker;
 
import api.endpoints.userEndpoints;
import api.payload.User;
import io.restassured.response.Response;
 
public class UserTests {
 
	Faker faker;
	User userPayload;
 
//	public Logger logger;
	
	@BeforeClass
	public void setupData() {
		faker = new Faker();
		userPayload = new User();
 
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	//logs
//		logger=LogManager.getLogger(this.getClass());
//		logger.debug("*****Debugging*********************************");
	
	}
 
	@Test(priority = 1) 
	public void testPostUser() 
	{
	//	logger.info("*** Creating User ***");
		Response response = userEndpoints.createUser(userPayload);
		response.then()
		.log().all();
 
		Assert.assertEquals(response.getStatusCode(), 200);
		//logger.info("*** User is created ***");
 
	}
 
	@Test(priority = 2)
	public void testGetUserByName() {
		//logger.info("*** Displaying User info ***");
 
		Response response = userEndpoints.readUser(this.userPayload.getUsername());
		response.then().log().all();
 
		Assert.assertEquals(response.getStatusCode(), 200);
		//logger.info("*** User info is displayed ***");
 
	}
 
	@Test(priority = 3)
	public void testUpdateUserByName() {
		//logger.info("*** Updating User ***");
 
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.userStatus =1;
 
		Response response = userEndpoints.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all(); // .body().statusCode(200); we also wright validation here
		Assert.assertEquals(response.getStatusCode(), 200);
		//logger.info("*** User Updated ***");
 
		// Checking data after test
		//logger.info("*** Displaying updated User's info ***");
 
		Response responseafterUpdate = userEndpoints.readUser(this.userPayload.getUsername());
		responseafterUpdate.then().log().all();
		Assert.assertEquals(responseafterUpdate.getStatusCode(), 200);
		//logger.info("*** updated User info is displayed ***");
 
	}
 
	@Test(priority = 4)
	public void testDeleteUserByName() {
		//logger.info("*** Deleting User ***");
 
		Response response = userEndpoints.deleteUser(this.userPayload.getUsername());
		Assert.assertEquals(response.getStatusCode(), 200);
		//logger.info("*** User Deleted ***");
 
	}
 
}
 
 
