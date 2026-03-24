package edu.snhu.cmitchell.projectOne;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class Task {

	//private attributes for task
	private String id;
	private String name;
	private String description;

	//constructor 
	public Task(String id, String name, String description) {
		
		//calls setters
		setId(id);
		setName(name);
		setDescription(description);
		
		
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * @param description
	 */
	public void setDescription(String description) {
		
		if (description == null) {
			throw new IllegalArgumentException("Description cannot be null");
		}
		else if (description.length() > 50) {
			throw new IllegalArgumentException("Description cannot exceed 50 characters");
		}
		else if (description == "") {
			throw new IllegalArgumentException("Description cannot be empty string");
		}
		this.description = description; 
		
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * @param name
	 */
	public void setName(String name) {
		
		if (name == null) {
			throw new IllegalArgumentException("Name cannot be null");
		}
		else if (name.length() > 20) {
			throw new IllegalArgumentException("Name cannot exceed 20 characters");
		}
		else if (name == "") {
			throw new IllegalArgumentException("Name cannot be empty string");
		}
		this.name = name;
	}

	/**
	 * checks for null value
	 * checks for valid length
	 * checks for empty string
	 * unique ID requirement enforced in task service
	 * method is private - ID Cannot be changed
	 * @param id
	 */
	private void setId(String id) {
		
		if (id == null) {
			throw new IllegalArgumentException("Id Cannot be null");
		}
		else if (id == "") {
			throw new IllegalArgumentException("Id cannot be empty string");
		}
		else if (id.length() > 10) {
			throw new IllegalArgumentException("Id cannot exceed 10 characters");
		}
		this.id = id;
		
	}

	//getters 
	public String getId() {
		
		return id;
	}

	public String getName() {

		return name;
	}

	public String getDescription() {
		
		return description;
	}

}
