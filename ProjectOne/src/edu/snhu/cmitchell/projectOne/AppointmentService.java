package edu.snhu.cmitchell.projectOne;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;


public class AppointmentService {
	
	//private list to hold appointments
	private List<Appointment> appointments;
	
	
	//constructor
	public AppointmentService() {
		
		appointments = new ArrayList<>();
	}



	/**
	 * Method to add new appointment
	 * checks for null
	 * checks for duplicate
	 * add appointment to appointment list
	 * @param newAppointment
	 */
	public void add(Appointment newAppointment) {
		
		if (newAppointment == null) {
			throw new IllegalArgumentException("Appointment cannot be null");
		}
		boolean isDuplicate = false;
		for (Appointment appointment : appointments) {
			if (appointment.getId().equals(newAppointment.getId())) {
				isDuplicate = true;
				break;
			}
		}
		if(isDuplicate) {
			throw new IllegalArgumentException("Cannot add duplicate appointment ID");
		}
		
		appointments.add(newAppointment);
		
	}



	/**
	 * method to return appointment 
	 * from list by ID
	 * iterates through appointment list
	 * checks for match by ID
	 * returns appointment if match is found
	 * else returns null
	 * @param id
	 * @return
	 */
	public Appointment get(String id) {
		
		for (Appointment appointment : appointments) {
			if (appointment.getId().equals(id)) {
				return appointment;
			}
		}
		return null;
	}



	/**
	 * method to remove appointment from list
	 * by ID
	 * checks for null
	 * checks for match
	 * if matching ID found, removes
	 * appointment from list
	 * if no match is found
	 * throws no such element exception
	 * @param id
	 */
	public void remove(String id) {
		
		if (id == null) {
			throw new IllegalArgumentException("Cannot remove by null id");
		}
		Appointment toRemove = null;
		for (Appointment appointment : appointments) {
			if (appointment.getId().equals(id)) {
				toRemove = appointment;
				break;
			}
		}
		
		if (toRemove != null) {
			appointments.remove(toRemove);
		}
		else {
			throw new NoSuchElementException("Appointment id " + id + " does not exist");
		}
		
	}
	
	

}
