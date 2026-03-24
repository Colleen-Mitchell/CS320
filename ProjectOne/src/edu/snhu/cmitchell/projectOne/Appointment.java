package edu.snhu.cmitchell.projectOne;

import java.util.Date;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class Appointment {

	//private data members for appointment 
	private String id;
	private Date date;
	private String description;

	//constructor with all required attributes
	public Appointment(String id, Date date, String description) {
		setId(id);
		setDate(date);
		setDescription(description);
	}

	/**
	 * Check for null
	 * check for length
	 * check for empty string
	 * @param description
	 */
	public void setDescription(String description) {
		
		if (description == null) {
			throw new IllegalArgumentException("Description cannot be null");
		}
		else if (description.length() > 50) {
			throw new IllegalArgumentException("Description cannot exceed 50 characters");
		}
		this.description = description;
		
	}

	/**
	 * Check for null
	 * check for valid future date
	 * @param date
	 */
	public void setDate(Date date) {
		
		if (date == null) {
			
			throw new IllegalArgumentException("Date cannot be null");
		}
		else if (date.before(new Date())) {
			throw new IllegalArgumentException("Date cannot be in the past");
		}
		
		this.date = date;
	}

	/**
	 * Private method - ID cannot be changed 
	 * Check for null
	 * check for length
	 * check for empty string
	 * 
	 * @param id
	 */
	private void setId(String id) {
		if (id == null) {
			throw new IllegalArgumentException("Id cannot be null");
		}
		else if (id.length() > 10) {
			throw new IllegalArgumentException("Id cannot exceed 10 characters");
		}
		else if (id == "") {
			throw new IllegalArgumentException("Id cannot be empty string");
		}
		this.id = id;
	}

	//Getters
	public String getId() {
		
		return id;
	}

	public Date getDate() {
		
		return date;
	}

	public String getDescription() {
		
		return description;
	}
	

}
