package edu.snhu.cmitchell.projectOne;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ContactTest {
	
	//Valid edge variables for testing
	private final String ValidMinId = "1";
	private final String ValidMaxId = "0123456789";
	private final String ValidMinFirstName = "A";
	private final String ValidMaxFirstName = "ABCDEFGHIJ";
	private final String ValidMinLastName = "Z";
	private final String ValidMaxLastName = "ZYXWVUTSRQ";
	private final String ValidNumber = "1234567890";
	private final String ValidMinAddress = "a";
	private final String ValidMaxAddress = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234";
	
	/////////////////////////////////////////////////////////////////
	/// Contact ID Test
	/// /////////////////////////////////////////////////////////////
	@Test
	public void testId_WithValidMinId_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMinId, myTestContact.getId());
	}

	@Test
	public void testId_WithVAlidMaxId_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMaxId, myTestContact.getId());
	}
	
	@Test
	public void testId_WithNullValue_throwsIllegalArgumentException() {
		
		
		Assertions.assertThrows(IllegalArgumentException.class,() -> new Contact(null,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress));
	}
	
	@Test
	public void testId_WithMoreThanMaxCharacters_throwsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,() -> new Contact(ValidMaxId + "1",ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress));
	}
	
	@Test
	public void testId_WithEmptyString_throwsIllegalArgumentException() {
		
	
		Assertions.assertThrows(IllegalArgumentException.class,() -> new Contact("",ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress));
	}
		
	/// /////////////////////////////////////////////////////////////////
	/// Contact First Name Test
	/// /////////////////////////////////////////////////////////////
	@Test
	public void testFirstName_WithValidMinFirstName_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMinFirstName, myTestContact.getFirstName());
		
	}
	
	@Test
	public void testFirstName_WithValidMaxFirstName_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMaxFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMaxFirstName, myTestContact.getFirstName());
		
	}
	
	@Test
	public void testFirstName_WithNullValue_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setFirstName(null));
	}
	@Test
	public void testFirstName_WithMoreThanMaxCharacters_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setFirstName(ValidMaxFirstName + "A"));
	}
	
	@Test
	public void testFirstName_WithEmptyString_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setFirstName(""));
	}
	
	
	
	/// /////////////////////////////////////////////////////////////////
	/// Contact Last Name
	@Test
	public void testLastName_WithValidMinLasstName_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMinLastName, myTestContact.getLastName());
		
	}
	
	@Test
	public void testLastName_WithValidMaxLasstName_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMaxFirstName,ValidMaxLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMaxLastName, myTestContact.getLastName());
		
	}
	@Test
	public void testLastName_WithNullValue_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setLastName(null));
	}
	@Test
	public void testLasstName_WithMoreThanMaxCharacters_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setLastName(ValidMaxLastName + "Z"));
	}
	
	@Test
	public void testLasstName_WithEmptyString_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setLastName(""));
	}
	/// /////////////////////////////////////////////////////////////
	/// Contact Phone Number Test
	/// 	/// /////////////////////////////////////////////////////////////////
	@Test
	public void testNumber_WithValidNumber_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMinFirstName,ValidMaxLastName,ValidNumber,ValidMinAddress);
		Assertions.assertEquals(ValidNumber, myTestContact.getNumber());
	}
	@Test
	public void testNumber_WithNullValue_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setNumber(null));
	}
	@Test
	public void testNumber_WithMoreThanMaxCharacters_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setNumber(ValidNumber + "1"));
	}
	@Test
	public void testNumber_WithLessThan10Digits_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setNumber("123456789"));
	}
	@Test
	public void testNumber_WithMultipleIllegalCharacters_throwsIllegalArgumentException() {
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setNumber("ABC4567890"));
	}
	
	@Test
	public void testNumber_WithOneIllegalCharacter_throwsIllegalArgumentException() {
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setNumber("123456789A"));
	}
	/// /////////////////////////////////////////////////////////////
	/// /////////////////////////////////////////////////////////////////
	/// Contact Address Test
	/// /////////////////////////////////////////////////////////////

	@Test
	public void testAddress_WithMinValidAddress_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMinFirstName,ValidMaxLastName,ValidNumber,ValidMinAddress);
		
		Assertions.assertEquals(ValidMinAddress, myTestContact.getAddress());
	}
	@Test
	public void testAddress_WithMaxValidAddress_IsSuccessful() {
		
		Contact myTestContact = new Contact(ValidMaxId,ValidMinFirstName,ValidMaxLastName,ValidNumber,ValidMaxAddress);
		
		Assertions.assertEquals(ValidMaxAddress, myTestContact.getAddress());
	}
	@Test
	public void testAddress_WithNullValue_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setAddress(null));
	}
	@Test
	public void testAddress_WithMoreThanMaxCharacters_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setAddress(ValidMaxAddress + "A"));
	}
	@Test
	public void testAddress_WithEmptyString_throwsIllegalArgumentException() {
		
		Contact myTestContact = new Contact(ValidMinId,ValidMinFirstName,ValidMinLastName,ValidNumber,ValidMinAddress);
		Assertions.assertThrows(IllegalArgumentException.class,() -> myTestContact.setAddress(""));
	}
}
