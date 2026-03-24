package edu.snhu.cmitchell.projectOne;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;


public class ContactService {

	//Private list to hold contacts
	private List<Contact> contacts;
	
	//Constructor
	public ContactService() {
		
		//Create new array list each time constructor is called
		contacts = new ArrayList<>();
	}

	//Method to add contact
	public void add(Contact newContact) {
		
		//check for null value
		if(newContact == null) {
			throw new IllegalArgumentException("Cannot add null contact");
		}
		//condition for duplicate
		boolean isDuplicate = false;
		//loop to find matching id to check for duplicates
		for (Contact contact : contacts) {
			if (contact.getId().equals(newContact.getId())) {
				isDuplicate = true;
				break;
				
			}
		}
		//if duplicate is found
		if (isDuplicate) {
			throw new IllegalArgumentException("Cannot add Contact with duplicate id " + newContact.getId());
		}
		//else add new contact
		contacts.add(newContact);
	}
	
	/**
	 * Get Contact by Id
	 * Returns Contact if found
	 * otherwise returns null
	 * @param Id - Contact ID
	 * @return - Contact 
	 */
	public Contact get(String Id) {
		//loop through contacts to get matching id
		for (Contact contact : contacts) {
			if (contact.getId().equals(Id)) {
				return contact;
			}
		}
		return null;
	}

	/**
	 * Method for removing contact by id
	 * checks for null if value
	 * loops through contacts for match
	 * if match is found contact is removed
	 * if no match is found no such element thrown
	 * @param id
	 */
	public void remove(String id) {
		
		if (id == null) {
			throw new IllegalArgumentException("Id to remove cannot be null");
		}
		Contact toRemove = null;
		for (Contact contact : contacts) {
			if (contact.getId().equals(id)) {
				toRemove = contact;
				break;
			}
		}
		
		if (toRemove != null) {
			contacts.remove(toRemove);
		}
		else {
			throw new NoSuchElementException("ID " + id + " does not exist");
		}
	}

	/**
	 * Method to edit first name of contact in list
	 * check for null id
	 * loop through contacts for match
	 * if match is found, edit first name with passed parameter
	 * if no match is found, no such element exception is thrown
	 * @param id
	 * @param newFirstName
	 */
	public void editFirstName(String id, String newFirstName) {
		
		if (id == null) {
			throw new IllegalArgumentException("Id to edit cannot be null");
		}
		
		boolean found = false;
		for (Contact contact : contacts) {
			if (contact.getId().equals(id)) {
				found = true;
				contact.setFirstName(newFirstName);
			}
		}
		
		if (!found) {
			throw new NoSuchElementException("ID " + id + " does not exist");
		}
		
	}

	/**
	 * Method to edit last name of contact in list
	 * check for null id value
	 * loop through contacts to find matching id
	 * if match is found, update last name
	 * if no match is found, throw no such element
	 * @param id
	 * @param newLastName
	 */
	public void editLastName(String id, String newLastName) {
		
		if (id == null) {
			throw new IllegalArgumentException("Id to edit cannot be null");
		}
		
		boolean found = false;
		for (Contact contact : contacts) {
			if (contact.getId().equals(id)) {
				found = true;
				contact.setLastName(newLastName);
			}
		}
		if (!found) {
			throw new NoSuchElementException("ID " + id + " does not exist");
		}
		
	}

	/**
	 * method to edit phone number of contact in list
	 * check for null id 
	 * loop through contacts for matching id
	 * if match is found, update number
	 * if not match is found, throw no such element
	 * @param id
	 * @param newNumber
	 */
	public void editNumber(String id, String newNumber) {
		
		if (id == null) {
			throw new IllegalArgumentException("Id to edit cannot be null");
		}
		
		boolean found = false;
		for (Contact contact : contacts) {
			if (contact.getId().equals(id)) {
				found = true;
				contact.setNumber(newNumber);
			}
		}
		
		if (!found) {
			throw new NoSuchElementException("ID " + id + " does not exist");
		}
	}

	/**
	 * method to edit address of contact in list
	 * check for null id
	 * loop through contacts to find matching id
	 * if match is found, update address
	 * if no match is found, throw no such element 
	 * @param id
	 * @param newAddress
	 */
	public void editAddress(String id, String newAddress) {
		
		if (id == null) {
			throw new IllegalArgumentException("Id to edit cannot be null");
		}
		
		boolean found = false;
		for (Contact contact : contacts) {
			if (contact.getId().equals(id)) {
				found = true;
				contact.setAddress(newAddress);
			}
		}
		
		if (!found) {
			throw new NoSuchElementException("ID " + id + " does not exist");
		}
	}
}
