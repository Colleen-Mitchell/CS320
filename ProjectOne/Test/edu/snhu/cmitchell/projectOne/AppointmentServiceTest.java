package edu.snhu.cmitchell.projectOne;

import java.util.Date;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentServiceTest {
	
	private AppointmentService service;
	
	////Valid Edge Variables For Testing ID
	private final String ValidId = "1";
	private final String NewValidId = "1234567890";
	
	//Helper method to get valid date 1 day in the future
	private Date getFutureDate() {
		return new Date(System.currentTimeMillis() + 86400000);
	}
	//Valid date for testing
	Date TestDate = getFutureDate();
		
	
	//Valid edge variables for Description
	private final String ValidDescription = "a";
	private final String NewValidDescription = "0987654321abcdefghij0987654321abcdefghij0987654321";
	
	@BeforeEach
	public void setUp() {
		service = new AppointmentService();
	}
	
	////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/// ADD
	/// ////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Test
	public void testAddAppointment_WithValidAppointment_IsSuccessful() {
		
		Appointment newAppointment = new Appointment(ValidId,TestDate,ValidDescription);
		service.add(newAppointment);
		Assertions.assertEquals(service.get(newAppointment.getId()),newAppointment);

	}
	@Test
	public void testAddAppointment_WithMultipleAppointments_IsSuccesful() {
		Appointment newAppointment = new Appointment(ValidId,TestDate,ValidDescription);
		Appointment newAppointment2 = new Appointment (NewValidId, TestDate, NewValidDescription);
		service.add(newAppointment);
		service.add(newAppointment2);
		Assertions.assertEquals(service.get(newAppointment.getId()),newAppointment);
		Assertions.assertEquals(service.get(newAppointment2.getId()),newAppointment2);
	}
	@Test
	public void testAddAppointment_WithDuplicateAppointment_ThrowsIllegalArgumentException() {
		
		Appointment newAppointment = new Appointment(ValidId,TestDate,ValidDescription);
		service.add(newAppointment);
		Assertions.assertNotNull(service.get(newAppointment.getId()));
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.add(newAppointment));
	}
	@Test
	public void testAddAppointment_WithNull_ThrowsIllegalArgumentException() {
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.add(null));
	}
	
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/// DELETE
	/// //////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Test
	public void testDeleteAppointment_WithValidExistingAppointment_IsSuccesful() {
		
		Appointment newAppointment = new Appointment(ValidId,TestDate,ValidDescription);
		service.add(newAppointment);
		Assertions.assertNotNull(service.get(newAppointment.getId()));
		
		service.remove(newAppointment.getId());
		
		Assertions.assertNull(service.get(newAppointment.getId()));
	}
	@Test
	public void testDeleteAppointment_WithMultipleElements_IsSuccesful() {
		Appointment newAppointment = new Appointment(ValidId,TestDate,ValidDescription);
		Appointment newAppointment2 = new Appointment (NewValidId, TestDate, NewValidDescription);
		
		service.add(newAppointment);
		service.add(newAppointment2);
		
		Assertions.assertNotNull(service.get(newAppointment.getId()));
		Assertions.assertNotNull(service.get(newAppointment2.getId()));
		
		service.remove(newAppointment.getId());
		service.remove(newAppointment2.getId());
		
		Assertions.assertNull(service.get(newAppointment.getId()));
		Assertions.assertNull(service.get(newAppointment2.getId()));
		
	}
	@Test
	public void testDeleteAppointment_WithNullAppointment_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()->service.remove(null));
	}
	@Test
	public void testDeleteAppointment_WithNonExistingElement_NoSuchElementException() {
		Assertions.assertNull(service.get(NewValidId));
		Assertions.assertThrows(NoSuchElementException.class,()-> service.remove(NewValidId));
	}
	@Test
	public void testDeleteAppointment_WithNonExistingId_WithMultipleElements_ThrowsNoSuchElementExceptiom() {
		Appointment newAppointment = new Appointment(ValidId,TestDate,ValidDescription);
		Appointment newAppointment2 = new Appointment (NewValidId, TestDate, NewValidDescription);
		
		service.add(newAppointment);
		service.add(newAppointment2);
		
		Assertions.assertNotNull(service.get(newAppointment.getId()));
		Assertions.assertNotNull(service.get(newAppointment2.getId()));
		
		Assertions.assertNull(service.get("0000"));
		Assertions.assertThrows(NoSuchElementException.class,()-> service.remove("0000"));
	}

}
