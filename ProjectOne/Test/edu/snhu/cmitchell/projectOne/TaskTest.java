package edu.snhu.cmitchell.projectOne;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskTest {

	//Valid edge variables for testing
	private final String MinValidId = "1";
	private final String MaxValidId = "1234567890";
	private final String MinValidName = "a";
	private final String MaxValidName = "1234567890abcdefghij";
	private final String MinValidDescription = "A";
	private final String MaxValidDescription = "1234567890abcdefghij1234567890abcdefghij1234567890";
	
	////////////////////////////////////////////////////////////////////////////////////////////////
	/// ID
	/// ///////////////////////////////////////////////////////////////////////////////////////////
	@Test
	//test min length valid id
	public void testId_WithValidMinId_IsSuccessful() {
		
		Task testTask = new Task(MinValidId,MinValidName,MinValidDescription);
		Assertions.assertEquals(MinValidId, testTask.getId());
		
	}
	@Test
	//test max length valid id
	public void testId_WithValidMaxId_IsSuccessful() {
		
		Task testTask = new Task(MaxValidId,MinValidName,MinValidDescription);
		Assertions.assertEquals(MaxValidId,testTask.getId());
	}
	
	@Test
	//test null id
	public void testId_WithNullId_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class, ()-> new Task(null,MinValidName,MinValidDescription));
	}
	@Test
	//test >10 length Id
	public void testId_WithExceedsMaxCharacters_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MaxValidId + "1",MinValidName,MinValidDescription));
		
	}
	@Test
	//test empty string id
	public void testId_WithEmptyStringId_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class, ()-> new Task("",MinValidName,MinValidDescription));
	}

	////////////////////////////////////////////////////////////////////////////////////////////////
	/// Name
	/// ///////////////////////////////////////////////////////////////////////////////////////////
	@Test
	//test min length name
	public void testName_WithValidMinName_IsSuccessful() {
		
		Task testTask = new Task(MinValidId,MinValidName,MinValidDescription);
		
		Assertions.assertEquals(MinValidName,testTask.getName());
		
	}
	
	@Test
	//test max length name
	public void testName_WithValidMaxName_IsSuccessful() {
		
		Task testTask = new Task(MinValidId,MaxValidName,MinValidDescription);
		
		Assertions.assertEquals(MaxValidName,testTask.getName());
		
	}
	
	@Test
	//test null name
	public void testName_WithNullName_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MinValidId, null,MinValidDescription));
		
	}
	
	@Test
	//test >20 length name
	public void testName_WithExceedsMaxCharacters_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MinValidId,MaxValidName + "A",MinValidDescription));
		
	}
	
	@Test
	//test empty string name
	public void testName_WithEmptyString_ThrowsIllegalArgumenException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MinValidId,"",MinValidDescription));
		
	}

	
	////////////////////////////////////////////////////////////////////////////////////////////////
	/// Description
	/// ///////////////////////////////////////////////////////////////////////////////////////////
	@Test
	//test min length description
	public void testDescription_WithMinValidDescription_IsSuccesful() {
	
		Task testTask = new Task(MinValidId,MinValidName,MinValidDescription);
		Assertions.assertEquals(MinValidDescription,testTask.getDescription());
	}
	@Test
	//test make length description
	public void testDescription_WithMaxValiddescription_IsSuccesful() {
		
		Task testTask = new Task(MinValidId,MinValidName,MaxValidDescription);
		Assertions.assertEquals(MaxValidDescription,testTask.getDescription());
	}
	
	@Test
	//test null description
	public void testDescription_WithNullDescription_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MinValidId,MinValidName,null));
		
	}
	@Test
	//test >50 length description
	public void testDescription_WithExceedsMaxCharactersDescription_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MinValidId,MinValidName,MaxValidDescription + "A"));
	}
	@Test
	//test empty string description
	public void testDescription_WithEmptyStringDescription_ThrowsIllegalArgumentException() {
		
		Assertions.assertThrows(IllegalArgumentException.class,()-> new Task(MinValidId,MinValidName,""));
	}
}
