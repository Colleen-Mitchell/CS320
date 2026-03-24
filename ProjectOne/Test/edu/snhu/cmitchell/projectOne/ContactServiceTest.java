package edu.snhu.cmitchell.projectOne;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	
	
	private ContactService service;
	//Valid edge variables for testing
	private final String ValidId = "1";
	private final String NewValidId = "2";
	private final String ValidFirstName = "A";
	private final String NewValidFirstName = "ABCDEFGHIJ";
	private final String ValidLastName = "Z";
	private final String NewValidLastName = "ZYXWVUTSRQ";
	private final String ValidNumber = "1234567890";
	private final String NewValidNumber = "0987654321";
	private final String ValidAddress = "a";
	private final String NewValidAddress = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234";
	
	//create new contact list for each test
	@BeforeEach
	public void setUp() {
		service = new ContactService();
	}
	
	///////////////////////////////////////////////////////////////////////////////
	/// ADD
	/// ///////////////////////////////////////////////////////////////////////////
	@Test
	public void testAdd_AddWithValidNewElement_IsSuccesfull() {
		//Arrange - Create a contact
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		//Act - Add to service
		service.add(newContact);
		//Assert - Check contact was added
		Assertions.assertEquals(service.get(newContact.getId()),newContact);
	}
	
	@Test
	public void testAdd_WithMultipeElements_IsSuccesful() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertEquals(service.get(newContact.getId()),newContact);
		Assertions.assertEquals(service.get(newContact2.getId()),newContact2);
	}
	
	@Test
	public void testAdd_AddWithDuplicateElement_ThrowsIllegalException() {
		//Arrange - Create a contact
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		//Act - Add to service
		service.add(newContact);
		Assertions.assertNotNull(service.get(newContact.getId()));
		//Assert -Illegal argument exception when duplicated element added
		Assertions.assertThrows(IllegalArgumentException.class, ()->service.add(newContact));
	}
	
	@Test
	public void testAdd_AddWithNullElement_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.add(null));
	}

	///////////////////////////////////////////////////////////////////////////////
	/// DELETE
	/// ///////////////////////////////////////////////////////////////////////////
	@Test
	public void testDelete_DeleteWithValidExistingID() {
		//Arrange - Create a contact & add to service
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		service.add(newContact);
		Assertions.assertNotNull(service.get(newContact.getId()));
		//act remove element from service
		service.remove(newContact.getId());
		//assert element does not exist
		Assertions.assertNull(service.get(newContact.getId()));
	}
	
	@Test
	public void testDelete_WithMultipleElements_IsSuccesful() {
		
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		service.remove(newContact.getId());
		service.remove(newContact2.getId());
		
		Assertions.assertNull(service.get(newContact.getId()));
		Assertions.assertNull(service.get(newContact2.getId()));
	}
	
	
	@Test
	public void testDelete_DeleteWithNullId_throwsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.remove(null));
	}
	
	@Test
	public void testDelete_DeleteNonExistingElement_WithMultipleElements_throwsNoSuchElemetException() {
		
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.remove("0000"));
		
	}
	
	@Test
	public void testDelete_DeleteWithNonExistingId_throwsNoSuchElementException() {
		
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.remove("0000"));
		
	}
	
	/// ///////////////////////////////////////////////////////////////////////////////
	/// EDIT First Name
	/// ///////////////////////////////////////////////////////////////////////////////
	@Test
	public void testEditFirstName_WithValidExistingID_IsSuccessful() {
		//arrange - create contact and add
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		service.add(newContact);
		Assertions.assertNotNull(service.get(newContact.getId()));
		//act - edit first name
		service.editFirstName(newContact.getId(),NewValidFirstName);
		//assert edit first name matches new first name
		Assertions.assertEquals(NewValidFirstName,service.get(newContact.getId()).getFirstName());
		
	}
	
	@Test
	public void testEditFirstName_WithMultipleElements_IsSuccesful() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		service.editFirstName(newContact.getId(), "Bill");
		service.editFirstName(newContact2.getId(), "Joe");
		
		Assertions.assertEquals("Bill",service.get(newContact.getId()).getFirstName());
		Assertions.assertEquals("Joe",service.get(newContact2.getId()).getFirstName());
	}
	@Test
	public void testEditFirstName_WithNonExistingId_ThrowsNoSuchElementException() {
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editFirstName("0000",NewValidFirstName));
	}
	@Test
	public void testEditFirstName_WithNonExistingId_WithMultipleElements_ThrowsNoSuchElementException() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editFirstName("0000",NewValidFirstName));
	}
	@Test
	public void testEditFirstName_WithNullId_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.editFirstName(null,NewValidFirstName));
	}
	/// ///////////////////////////////////////////////////////////////////////////////
	/// EDIT LAST NAME
	/// ///////////////////////////////////////////////////////////////////////////////
	@Test
	public void testEditLastName_WithValidExistingID_IsSuccessful() {
		//arrange - create contact and add
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		service.add(newContact);
		Assertions.assertNotNull(service.get(newContact.getId()));
		//act - edit last name
		service.editLastName(newContact.getId(),NewValidLastName);
		//assert edit last name matches new last name
		Assertions.assertEquals(NewValidLastName,service.get(newContact.getId()).getLastName());
	}
	
	@Test
	public void testEditLastName_WithMultipleElements_IsSuccesful() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		service.editLastName(newContact.getId(),"Smith");
		service.editLastName(newContact2.getId(), "Jones");
		
		Assertions.assertEquals("Smith",service.get(newContact.getId()).getLastName());
		Assertions.assertEquals("Jones",service.get(newContact2.getId()).getLastName());
	}
	@Test
	public void testEditLastName_WithNonExistingId_ThrowsNoSuchElementException() {
		
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editLastName("0000",NewValidLastName));
				
	}
	@Test
	public void testEditLastName_WithNonExistingID_WithMultipleElements_ThrowsNoSuchElementException() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editLastName("0000",NewValidLastName));
	}
	@Test
	public void testEditLastName_WithNullId_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.editLastName(null,NewValidLastName));
	}
	/// ///////////////////////////////////////////////////////////////////////////////
	/// EDIT NUMBER
	/// ///////////////////////////////////////////////////////////////////////////////
	@Test
	public void testEditNumber_WithValidExistingID_IsSuccessful() {
		//arrange - create contact and add
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		service.add(newContact);
		Assertions.assertNotNull(service.get(newContact.getId()));
		//act - edit number
		service.editNumber(newContact.getId(),NewValidNumber);
		//assert edit number name matches new number
		Assertions.assertEquals(NewValidNumber,service.get(newContact.getId()).getNumber());
	}
	@Test
	public void testEditNumber_WithMultipleElements_IsSuccesful() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		service.editNumber(newContact.getId(),"1111111111");
		service.editNumber(newContact2.getId(),"2222222222");
		
		Assertions.assertEquals("1111111111",service.get(newContact.getId()).getNumber());
		Assertions.assertEquals("2222222222",service.get(newContact2.getId()).getNumber());
	}
	@Test
	public void testEditNumber_WithNonExistingId_ThrowsNoSuchElementException() {
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editNumber("0000",NewValidNumber));
	}
	@Test
	public void testEditNumber_WithNullId_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.editNumber(null,NewValidNumber));
	}
	/// ///////////////////////////////////////////////////////////////////////////////
	/// EDIT ADDRESS
	/// ///////////////////////////////////////////////////////////////////////////////
	@Test
	public void testEditAddress_WithValidExistingID_IsSuccessful() {
		//arrange - create contact and add
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		service.add(newContact);
		Assertions.assertNotNull(service.get(newContact.getId()));
		//act - edit address
		service.editAddress(newContact.getId(),NewValidAddress);
		//assert edit address matches address
		Assertions.assertEquals(NewValidAddress,service.get(newContact.getId()).getAddress());
	}
	@Test
	public void testEditAddress_WithMultipleElements_IsSuccesful() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		service.editAddress(newContact.getId(),"1 Ave");
		service.editAddress(newContact2.getId(), "2 St");
		
		Assertions.assertEquals("1 Ave",service.get(newContact.getId()).getAddress());
		Assertions.assertEquals("2 St", service.get(newContact2.getId()).getAddress());
	}
	@Test
	public void testEditAddress_WithNonExistingId_ThrowsNoSuchElementException() {
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editAddress("0000",NewValidAddress));
	}
	@Test
	public void testEditAddress_WithNonExistingId_WithMultipleElements_ThrowsNoSuchElementException() {
		Contact newContact = new Contact(ValidId,ValidFirstName,ValidLastName,ValidNumber,ValidAddress);
		Contact newContact2 = new Contact(NewValidId,NewValidFirstName,NewValidLastName,NewValidNumber,NewValidAddress);
		
		service.add(newContact);
		service.add(newContact2);
		
		Assertions.assertNotNull(service.get(newContact.getId()));
		Assertions.assertNotNull(service.get(newContact2.getId()));
		
		//confirm ID does not exist
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class, ()->service.editAddress("0000",NewValidAddress));
	}
	@Test
	public void testEditAddress_WithNullId_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.editAddress(null,NewValidAddress));
	}
}
