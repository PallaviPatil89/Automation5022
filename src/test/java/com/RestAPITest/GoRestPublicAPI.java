package com.RestAPITest;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.RestAPI.POJO.NewPostData;
import com.RestAPI.POJO.NewUserData;

import static org.hamcrest.Matchers.greaterThan;
import io.restassured.response.Response;

public class GoRestPublicAPI {
	String userEmail;
	int userId;
	int postUserId;
	int postId;

	// 1.Get number of users

	@Test(priority = 1)
	public void testGetNumberOfUsers() {
		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")

				.when().get("https://gorest.co.in/public/v2/users");

		// Verify response code to 200
		int actCode = res.getStatusCode();
		Assert.assertEquals(actCode, 200);
		System.out.println("Status code matched!");

		// Verify number of Users are above 0
		res.then().log().all();
		res.then().body("size()", greaterThan(0));

	}

	// 2. Create a new user

	@Test(priority = 2)
	public void testCreateNewUser() {
		userEmail = "test" + System.currentTimeMillis() + "@gmail.com";
		NewUserData data = new NewUserData();
		data.setName("John");
		data.setGender("Male");
		data.setEmail(userEmail);
		data.setStatus("active");

		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")
				.body(data)

				.when().post("https://gorest.co.in/public/v2/users");

		//Verify response code to 201
		Assert.assertEquals(res.getStatusCode(), 201);
		System.out.println("Status code matched!" + res.getStatusCode());

		res.then().log().body();
		
		//Store generate id from response and store as a environment variable
		userId = res.jsonPath().getInt("id");
		System.out.println("Generated user id is:" + userId);

	}

	// 3. Update existing user

	@Test(priority = 3, dependsOnMethods = "testCreateNewUser")
	public void testUpdateExistingUser() {
		NewUserData data = new NewUserData();
		data.setName("Tom");
		data.setGender("Male");
		data.setEmail(userEmail);
		data.setStatus("active");

		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")
				.body(data)

				.when().put("https://gorest.co.in/public/v2/users/"+userId);
        
		//Verify response code to 200
		
		Assert.assertEquals(res.getStatusCode(), 200);
		System.out.println("Status code matched!" + res.getStatusCode());

		res.then().log().body();
		String userName = res.jsonPath().getString("name");
		
		//Verify response contains “tom”
		Assert.assertEquals(userName, "Tom");
		System.out.println("Name is:" + userName);
	}

//4. Delete Existing User

	@Test(priority = 4, dependsOnMethods = "testCreateNewUser")
	public void testDeleteExistingUser() {
		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")

				.when().delete("https://gorest.co.in/public/v2/users/" + userId);

		//Verify response code to 204
		Assert.assertEquals(res.getStatusCode(), 204);
		System.out.println("Status code matched!" + res.getStatusCode());
        
		//Verify response contains message “No Content”
		Assert.assertTrue(res.getStatusLine().contains("No Content"));

		System.out.println("Status code matched!" + res.getStatusLine());
	}

	// 5) Get All Posts

	@Test(priority = 5)
	public void testGetAllPosts() {
		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")

				.when().get("https://gorest.co.in/public/v2/posts");

		// Verify response code to 200
		int actCode = res.getStatusCode();
		Assert.assertEquals(actCode, 200);
		System.out.println("Status code matched!");

		// Get the user id and use it next api like "user_id": 8229751
		res.then().log().all();

		postUserId = res.jsonPath().getInt("user_id[0]");

		System.out.println("Get the user id:" + postUserId);

	}

	// 6) Create Post
	@Test(priority = 6, dependsOnMethods = "testGetAllPosts")
	public void testCreateNewPost() {

		NewPostData pdata = new NewPostData();
		pdata.setUser_id(postUserId);
		pdata.setTitle("My First Post");
		pdata.setBody("This is a test post");

		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")
				.body(pdata)

				.when().post("https://gorest.co.in/public/v2/posts");

		//Verify response code to 201
		Assert.assertEquals(res.getStatusCode(), 201);
		System.out.println("Status code matched!" + res.getStatusCode());

		res.then().log().body();
		//Get the id of post and use it in further APIs
		postId = res.jsonPath().getInt("id");
		System.out.println("Generated user id is:" + postId);

	}

	// 7) Update Post
	@Test(priority = 7, dependsOnMethods = "testCreateNewPost")
	public void testUpdatePost() {
		NewPostData pdata = new NewPostData();
		pdata.setUser_id(postUserId);
		pdata.setTitle("My updated Post");
		pdata.setBody("This is a updated test post");

		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")
				.body(pdata)

				.when().put("https://gorest.co.in/public/v2/posts/" + postId);
		
       //Verify response code to 200 
		Assert.assertEquals(res.getStatusCode(), 200);
		System.out.println("Status code matched!" + res.getStatusCode());

		res.then().log().body();
	}

	// 8) Delete Post
	@Test(priority = 8, dependsOnMethods = "testCreateNewPost")
	public void testDeletePost() {
		Response res = given().header("Content-Type", "application/json").header("Accept", "application/json")
				.header("Authorization", "Bearer 94cffb0c4b37e65eeeff2100e634802f9b5fbaa81639a02d0678bf83cf554f1f")

				.when().delete("https://gorest.co.in/public/v2/posts/" + postId);
		
		//Verify response code to 204
		Assert.assertEquals(res.getStatusCode(), 204);
		System.out.println("Status code matched!" + res.getStatusCode());
        
		//Verify response contains message “No Content”
		Assert.assertTrue(res.getStatusLine().contains("No Content"));

		System.out.println("Status code matched!" + res.getStatusLine());

	}

}
