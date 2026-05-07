package com.TelecomAPIProject;

import static io.restassured.RestAssured.given;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.PojoClasses.ContactPojo;
import com.PojoClasses.UserPojo;

import io.restassured.response.Response;

public class ContactListApp 
{
	String userEmail;
	String token1;
	String token2;
	String contactId;
	
  @Test(priority=1)
  public void TC01_Post_AddNewUser() 
  {
	  System.out.println("-----------Add New User-----------");
	  
	  //generate payload
	  UserPojo user1 = new UserPojo();
	  LocalDateTime dateTime = LocalDateTime.now(); 
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

      // Create unique email
      userEmail = "Test" + dateTime.format(formatter) + "@fake.com";
	  
	  user1.setFirstName("Test");
	  user1.setLastName("User");
	  user1.setEmail(userEmail);
	  user1.setPassword("myPassword");
	 
	  
	  Response res = given()
			  		.header("Content-Type", "application/json")
			  		.body(user1)
			  		.when()
			  		.post("https://thinking-tester-contact-list.herokuapp.com/users");
	  
	  //status code assertion
	  res.then().statusCode(201);

	  //log the response
	  res.then().log().body();
	  
	  //Token1 to be stored
	  token1 = res.jsonPath().getString("token");
	  System.out.println("User created with token : "+token1);
  }
  
  @Test(priority=2)
  public void TC02_Get_GetUserProfile()
  {
	  System.out.println("-----------Get User Profile-----------");
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token1)
			  		.when()
			  		.get("https://thinking-tester-contact-list.herokuapp.com/users/me");
	  
	//status code assertion
	  res.then().statusCode(200);
	  
	//log the response
	  res.then().log().body();
  }
  
  @Test(priority=3)
  public void TC03_Patch_UpdateUser()
  {
	  System.out.println("-----------Update User-----------");
	  
	  //generate payload
	  UserPojo user2 = new UserPojo();
	  
	  user2.setFirstName("Updated");
	  user2.setLastName("Username");
	  user2.setEmail(userEmail);
	  user2.setPassword("myNewPassword");
	  
	  Response res = given()
			  		.header("Content-Type", "application/json")
			  		.header("Authorization","Bearer "+token1)
			  		.body(user2)
			  		.when()
			  		.patch("https://thinking-tester-contact-list.herokuapp.com/users/me");
	  
	//status code assertion
	  res.then().statusCode(200);
	  
	//log the response
	  res.then().log().body();
  }
  
  @Test(priority=4)
  public void TC04_Post_LoginUser()
  {
	  System.out.println("-----------Login User-----------");
	  
	//generate payload
	  UserPojo user3 = new UserPojo();
	  
	  user3.setEmail(userEmail);
	  user3.setPassword("myNewPassword");
	  
	  Response res = given()
			  		.header("Content-Type", "application/json")
			  		.body(user3)
			  		.when()
			  		.post("https://thinking-tester-contact-list.herokuapp.com/users/login");
	  
	  //status code assertion
	  res.then().statusCode(200);
	  
	  //log the response
	  res.then().log().body();
	  
	  //Token2 to be stored
	  token2 = res.jsonPath().getString("token");
	  System.out.println("User logged in with token : "+token2);
  }
  
  @Test(priority=5)
  public void TC05_Post_AddContact()
  {
	  System.out.println("-----------Add Contact-----------");
	  
	  ContactPojo contact1 = new ContactPojo();
	  contact1.setFirstName("John");
	  contact1.setLastName("Doe");
	  contact1.setBirthdate("1970-01-01");
	  contact1.setEmail("jdoe@fake.com");
	  contact1.setPhone("8005555555");
	  contact1.setStreet1("1 Main St.");
	  contact1.setStreet2("Apartment A");
	  contact1.setCity("Anytown");
	  contact1.setStateProvince("KS");
	  contact1.setPostalCode("12345");
	  contact1.setCountry("USA");
	  
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token2)
			  		.body(contact1)
			  		.when()
			  		.post("https://thinking-tester-contact-list.herokuapp.com/contacts");
	  
	  //status code assertion
	  res.then().statusCode(201);
	  
	  //log the response
	  res.then().log().body();
	
	  //ContactId to be stored
	  contactId = res.jsonPath().getString("_id");
	  System.out.println("User contact id : "+contactId);
  }
  
  @Test(priority=6)
  public void TC06_Get_GetContactList()
  {
	  System.out.println("-----------Get Contact List-----------");
	  
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token2)
			  		.when()
			  		.get("https://thinking-tester-contact-list.herokuapp.com/contacts");
	  
	  //status code assertion
	  res.then().statusCode(200);
	  
	  //log the response
	  res.then().log().body();
  }
  @Test(priority=7)
  public void TC07_Get_GetContact()
  {
	  System.out.println("-----------Get Contact-----------");
	  
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token2)
			  		.when()
			  		.get("https://thinking-tester-contact-list.herokuapp.com/contacts/"+contactId);
	  
	  //status code assertion
	  res.then().statusCode(200);
	  
	  //log the response
	  res.then().log().body();
  }
  
  @Test(priority=8)
  public void TC08_Put_UpdateContact()
  {
	  System.out.println("-----------Update Contact-----------");
	  
	  ContactPojo contact2 = new ContactPojo();
	  contact2.setFirstName("Amy");
	  contact2.setLastName("Miller");
	  contact2.setBirthdate("1992-02-02");
	  contact2.setEmail("amiller@fake.com");
	  contact2.setPhone("8005554242");
	  contact2.setStreet1("13 School St.");
	  contact2.setStreet2("Apt. 5");
	  contact2.setCity("Washington");
	  contact2.setStateProvince("QC");
	  contact2.setPostalCode("A1A1A1");
	  contact2.setCountry("Canada");
	  
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token2)
			  		.body(contact2)
			  		.when()
			  		.put("https://thinking-tester-contact-list.herokuapp.com/contacts/"+contactId);
	  
	  //status code assertion
	  res.then().statusCode(200);
	  
	  //email validation
	  String email_id=res.jsonPath().getString("email");
	  Assert.assertTrue(email_id.equals("amiller@fake.com"),"email id should match!");
	  
	  //log the response
	  res.then().log().body();
  }
  
  @Test(priority=9)
  public void TC09_Patch_UpdateContact()
  {
	  System.out.println("-----------Update Contact-----------");
	  
	  HashMap<String, String> payload = new HashMap<>();
	  payload.put("firstName", "Anna");
	  
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token2)
			  		.body(payload)
			  		.when()
			  		.patch("https://thinking-tester-contact-list.herokuapp.com/contacts/"+contactId);
	  
	  //status code assertion
	  res.then().statusCode(200);
	  
	  //First name validation
	  String name = res.jsonPath().getString("firstName");
	  Assert.assertTrue(name.equals("Anna"),"Name should match!");
	  
	  //log the response
	  res.then().log().body();
  }
  
  @Test(priority=10)
  public void TC10_Post_LogoutUser()
  {
	  System.out.println("-----------Logout User-----------");
	  
	  Response res = given()
			  		.header("Content-Type","application/json")
			  		.header("Authorization","Bearer "+token2)
			  		.when()
			  		.post("https://thinking-tester-contact-list.herokuapp.com/users/logout");
	  
	  //status code assertion
	  res.then().statusCode(200);		  		
  }
}
