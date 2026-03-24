package edu.snhu.cmitchell.projectOne;

import java.util.Date;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AppointmentTest {

	////Valid Edge Variables For Testing ID
	private final String MINVALIDID = "1";
	private final String MAXVALIDID = "1234567890";
	
	//Helper method to get valid date 1 day in the future
	private Date getFutureDate() {
		return new Date(System.currentTimeMillis() + 86400000);
	}
	//Valid date for testing
	Date TestDate = getFutureDate();
	//Helper method to get invalid date 1 day in the past
	private Date getPastDate() {
		return new Date(System.currentTimeMillis() - 86400000);
	}
	//Invalid date for testing
	Date PastDate = getPastDate();
	
	
	//Valid edge variables for Description
	private final String MINVALIDDESCRIPTION = "a";
	private final String MAXVALIDDESCRIPTION = "0987654321abcdefghij0987654321abcdefghij0987654321";
	

	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/// ID TESTS
	/// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Test
	//Test minimum ID length
	public void testID_WithMinValidId_IsSuccessful() {
		//create new appointment with minimum valid ID
		Appointment testAppointment = new Appointment(MINVALIDID,TestDate,MINVALIDDESCRIPTION);
		//verify appointment ID
		Assertions.assertEquals(MINVALIDID,testAppointment.getId());
	}
	@Test
	//test with max length ID
	public void testId_WithMaxValidId_IsSuccessful() {
		//create new appointment with valid max ID length
		Appointment testAppointment = new Appointment(MAXVALIDID,TestDate,MINVALIDDESCRIPTION);
		//Verify appointment ID
		Assertions.assertEquals(MAXVALIDID,testAppointment.getId());
	}
	
	@Test
	//Test with null id
	public void testId_WithNullId_ThrowsIllegalArgumentException() {
		//verify null ID throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Appointment(null,TestDate,MINVALIDDESCRIPTION));
	}
	
	@Test
	//test id with more than 10 characters
	public void testId_WithExceedsMaxLength_ThrowsIllegalArgumentException() {
		//verify ID>10 characters throws exception 
		Assertions.assertThrows(IllegalArgumentException.class, ()-> new Appointment(MAXVALIDID + "1",TestDate,MINVALIDDESCRIPTION));
		
	}
	
	@Test
	//test empty string ID
	public void testId_WithEmptyString_ThrowsIllegalArgumentException() {
		//verify empty string ID throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Appointment("",TestDate,MINVALIDDESCRIPTION));
	}
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/// DATE TEST
	/// //////////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Test
	//test valid future date
	public void testDate_WithValidFutureDate_IsSuccessful() {
		//create appointment with future date
		Appointment testAppointment = new Appointment(MINVALIDID,TestDate,MINVALIDDESCRIPTION);
		//verify appointment date
		Assertions.assertEquals(TestDate,testAppointment.getDate());
	}
	@Test
	//test with current date
	public void testDate_WithCurrentDate_IsSuccesful() {
		//create new appointment with current date
		Appointment testAppointment = new Appointment(MINVALIDID, new Date(),MINVALIDDESCRIPTION);
		//verify appointment date
		Assertions.assertEquals(new Date(),testAppointment.getDate());
	}
	@Test
	//test with null date
	public void testDate_WithNullDate_ThrowsIllegalArgumentException() {
		//verify null date throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Appointment(MINVALIDID,null,MINVALIDDESCRIPTION));
	}
	@Test
	//test with past date
	public void testDate_WithPastDate_ThrowsIllegalArgumentException() {
		//verify past date throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Appointment(MINVALIDID,PastDate,MINVALIDDESCRIPTION));
	}
	////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/// DESCRIPTION TESTS
	/// ////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Test
	//test with min length description
	public void testDescription_WithMinValidDescritption_IsSuccesful() {
		//create appointment with min length description
		Appointment testAppointment = new Appointment(MINVALIDID,TestDate,MINVALIDDESCRIPTION);
		//verify appointment description
		Assertions.assertEquals(MINVALIDDESCRIPTION,testAppointment.getDescription());
	}
	@Test
	//test with max length description 
	public void testDescription_WithMaxValidDescription_IsSuccesful() {
		//create appointment with max length description
		Appointment testAppointment = new Appointment(MINVALIDID,TestDate,MAXVALIDDESCRIPTION);
		//verify appointment description 
		Assertions.assertEquals(MAXVALIDDESCRIPTION,testAppointment.getDescription());
	}
	@Test
	//test with null description
	public void testDescription_WithNull_ThrowsIllegalArgumentException() {
		//verify null description throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()->new Appointment(MINVALIDID,TestDate,null));
	}
	@Test
	//test with description > 50
	public void testDescription_WithExceedsMaxLength_ThrowsIllegalArgumentException() {
		//verify description >50 throws exception
		Assertions.assertThrows(IllegalArgumentException.class, ()-> new Appointment(MINVALIDID,TestDate,MAXVALIDDESCRIPTION + "A"));
		
	}
}
