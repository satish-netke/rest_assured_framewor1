package api.test;
 
 
import java.util.logging.LogManager;
 
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
 
import api.endpoints.userEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
public class DDTests
{
	//public Logger logger;
	User userPayload;
	@Test(priority = 1, dataProvider = "Data",dataProviderClass = DataProviders.class)
	void testPostuser(String userId, String userName, String firstName, String lastName, String email, String password, String phone)
	{
	//	logger.info("***Creating User By Name ***");
 
	    // Convert only the ID to integer
	    int id = Integer.parseInt(userId);   // this is fine because Excel has 1010, 1020, 1030
 
	    userPayload = new User();
	    userPayload.setId(id);
	    userPayload.setUsername(userName);
	    userPayload.setFirstName(firstName);
	    userPayload.setLastName(lastName);
	    userPayload.setEmail(email);
	    userPayload.setPassword(password);
	    userPayload.setPhone(phone);
 
	    Response response = userEndpoints.createUser(userPayload);
	    Assert.assertEquals(response.getStatusCode(), 200);
	    
//		logger=LogManager.getLogger(this.getClass());
//	    logger.info("*** Created User By Name ***");
 
	}
 
 
	@Test(priority = 2, dataProvider = "UserNames",dataProviderClass = DataProviders.class)
	void testDeleteUserByName(String userName)
	{
		//logger.info("*** Deleting User By Name ***");
 
	    Response response = userEndpoints.deleteUser(userName);
	    Assert.assertEquals(response.getStatusCode(), 200, "User delete failed for: " + userName);
		//logger.info("*** User Deleted of ddtests ***");
 
	}
 
}
 
