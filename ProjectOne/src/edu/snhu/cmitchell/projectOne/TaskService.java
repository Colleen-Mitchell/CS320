package edu.snhu.cmitchell.projectOne;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class TaskService {

	//Private list to hold contacts
	private List<Task> tasks;
	
	//Constructor
	public TaskService() {
		
		//Create new array list each time constructor is called
		tasks = new ArrayList<>();
	}

	/**
	 * Method to add new task
	 * check for null
	 * check for duplicate
	 * @param newTask
	 */
	public void add(Task newTask) {
		
		if (newTask == null) {
			
			throw new IllegalArgumentException("New task cannot be null");
		}
		boolean isDuplicate = false;
		
		for (Task task : tasks) {
			if (task.getId() == newTask.getId()) {
				isDuplicate = true;
				break;
			}
		}
		if (isDuplicate) {
			throw new IllegalArgumentException("Cannot add duplicate ID");
		}
		tasks.add(newTask);
		
	}

	/**
	 * method to get existing task
	 * check for matching ID
	 * or returns null if not found
	 * @param id
	 * @return
	 */
	public Task get(String id) {
		
		for (Task task : tasks) {
			
			if (task.getId().equals(id)) {
				return task;
			}
		}
		return null;
	}

	/**
	 * method to remove task by ID
	 * checks for null
	 * checks for match
	 * if matching ID found, task is removed
	 * otherwise no such element thrown
	 * @param id
	 */
	public void remove(String id) {
		
		if (id == null) {
			throw new IllegalArgumentException("Cannot remove null id");
		}
		Task toRemove = null;
		for (Task task : tasks) {
			if (task.getId().equals(id)) {
				toRemove = task;
			}
		}
		if (toRemove != null) {
			tasks.remove(toRemove);
		}
		else {
			throw new NoSuchElementException("Task id " + id + " does not exists");
		}
		
	}

	/**
	 * Edit task name by Task ID
	 * checks for null
	 * find matching task by ID
	 * if match is found, update name
	 * if no match is found
	 * no such element thrown
	 * @param id
	 * @param newName
	 */
	public void editName(String id, String newName) {
		
		if (id == null) {
			throw new IllegalArgumentException("ID to edit cannot be null");
		}
		boolean found = false;
		for (Task task : tasks) {
			if (task.getId().equals(id)) {
				found = true;
				task.setName(newName);
				break;
			}
		}
		if (!found) {
			throw new NoSuchElementException("Task ID " + id + " does not exist");
		}
	}

	/**
	 * method to edit task description by task ID
	 * checks for null
	 * checks for matching ID
	 * if match is found, update description
	 * if no match is found, no such element thrown
	 * @param id
	 * @param newDescription
	 */
	public void editDescription(String id, String newDescription) {
		
		if (id == null) {
			throw new IllegalArgumentException("ID to edit cannot be null");
		}
		boolean found = false;
		for (Task task : tasks) {
			if (task.getId().equals(id)) {
				found = true;
				task.setDescription(newDescription);
				break;
			}
		}
		if (!found) {
			throw new NoSuchElementException("Task ID " + id + " does not exist");
		}
	}

	
}
