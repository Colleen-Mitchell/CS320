package edu.snhu.cmitchell.projectOne;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class Contact {

	//private attributes
	private String Id;
	private String firstName;
	private String lastName;
	private String number;
	private String address;

	//Constructor will all parameters
	public Contact(String Id, String firstName, String lastName, String number, String address) {
		
		//Call setters
		setId(Id);
		setFirstName(firstName);
		setLastName(lastName);
		setNumber(number);
		setAddress(address);
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * 
	 * @param address
	 */
	public void setAddress(String address) {
		
		//check for null parameter
		if (address == null) {
			throw new IllegalArgumentException("Address cannot be null");
		}
		//check for valid length
		else if (address.length() > 30) {
			throw new IllegalArgumentException("Address cannot exceed 30 characters");
		}
		//check for empty string
		else if (address == "") {
			throw new IllegalArgumentException("Address cannot be empty string");
		}
		//set address
		this.address = address;
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * 
	 * @param number
	 */
	public void setNumber(String number) {
		
		//check for null parameter
		if (number == null) {
			throw new IllegalArgumentException("Number cannot be null");
		}
		//check for valid length
		else if (number.length() != 10) {
			throw new IllegalArgumentException("Number must be exactly 10 digits long");
		}
		//Check for valid characters (0-9 digits)
		else if (!number.matches("\\d{10}")) {
			throw new IllegalArgumentException("Number must only contain digits 0-9");
		}
		//set number
		this.number = number;
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * 
	 * @param lastName
	 */
	public void setLastName(String lastName) {
		
		//check for null parameter
		if (lastName == null) {
			throw new IllegalArgumentException("Lasst name cannot be null");
		}
		//check for valid length
		else if (lastName.length() > 10) {
			throw new IllegalArgumentException("Lasst name cannot exceed 10 characters");
		}
		//check for empty string
		else if (lastName == "") {
			throw new IllegalArgumentException("Last name cannot be empty string");
		}
		//set last name
		this.lastName = lastName;
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * 
	 * @param firstName
	 */
	public void setFirstName(String firstName) {
		
		//check for null parameter
		if (firstName == null) {
			throw new IllegalArgumentException("First name cannot be null");
		}
		//check for valid length
		else if (firstName.length() > 10) {
			throw new IllegalArgumentException("First name cannot exceed 10 characters");
		}
		//check for empty string
		else if (firstName == "") {
			throw new IllegalArgumentException("First name cannot be empty string");
		}
		//set first name
		this.firstName = firstName;
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * 
	 * Private method - ID cannot be changed
	 * @param Id
	 */
	private void setId(String Id) {
		
		//check for null parameter
		if (Id == null) {
			throw new IllegalArgumentException("Id cannot be null");
		}
		//check for valid length
		else if (Id.length() > 10) {
			throw new IllegalArgumentException("Id cannot exceed 10 characters");
		}
		//check for empty string
		else if (Id == "") {
			throw new IllegalArgumentException("Id cannot be empty string");
		}
		//set ID
		this.Id = Id;
		
	}

	//Getters
	public String getId() {
		
		return Id;
	}

	public String getFirstName() {
		
		return firstName;
	}

	public String getLastName() {
		
		return lastName;
	}

	public String getAddress() {

		return address;

	}

	public String getNumber() {
		
		return number;
	}

}
