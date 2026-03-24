package edu.snhu.cmitchell.projectOne;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

	
	private TaskService service;
	
	//Valid edge variables for testing
	private final String ValidId1 = "1";
	private final String ValidId2 = "1234567890";
	private final String ValidId3 = "1234";
	private final String ValidName1 = "a";
	private final String ValidName2 = "1234567890abcdefghij";
	private final String ValidName3 = "ABC";
	private final String ValidDescription1 = "A";
	private final String ValidDescription2 = "1234567890abcdefghij1234567890abcdefghij1234567890";
	private final String ValidDescription3 = "Test Description";
	
	//create new task service instance before each test
	@BeforeEach
	public void setUp() {
		service = new TaskService();
	}
	
	//////////////////////////////////////////////////////////////////////////////////////
	/// ADD
	/// //////////////////////////////////////////////////////////////////////////////////

	//test adding single element 
	@Test
	public void testAdd_WithValidNewElement_IsSuccesful() {
		//create new task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add to service
		service.add(newTask);
		//verify new task added
		Assertions.assertEquals(service.get(newTask.getId()),newTask);
	}
	//test adding multiple
	@Test
	public void testAdd_WithMultipleElements_IsSuccesful() {
		//create new tasks
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3, ValidName3, ValidDescription3);
		
		//add tasks to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		
		//verify tasks added
		Assertions.assertEquals(service.get(newTask.getId()),newTask);
		Assertions.assertEquals(service.get(newTask2.getId()),newTask2);
		Assertions.assertEquals(service.get(newTask3.getId()), newTask3);
	}
	@Test
	//test adding duplicate
	public void testAdd_WithDuplicateElement_ThrowsIllegalArgumentException() {
		//create new task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add
		service.add(newTask);
		//verify not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		//verify adding duplicate throws exception 
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.add(newTask));
		
	}
	@Test
	//test adding null
	public void testAdd_WithNullElement_ThrowsIllegalArgumentException() {
		//verify adding null element throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.add(null));
	}
	/// //////////////////////////////////////////////////////////////////////////////////////
	/// DELETE
	/// //////////////////////////////////////////////////////////////////////////////////
	@Test
	//test delete 1 task
	public void testDelete_WithValidExistingElement_IsSuccesful() {
		//create task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add to service
		service.add(newTask);
		//verify not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		//remove task
		service.remove(newTask.getId());
		//verify null
		Assertions.assertNull(service.get(newTask.getId()));
	}
	@Test
	//delete multiples
	public void testDelete_WithMultipleElements_IsSuccesful() {
		//create new tasks
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3, ValidName3, ValidDescription3);
		//add to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		//verify tasks not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		Assertions.assertNotNull(service.get(newTask2.getId()));
		Assertions.assertNotNull(service.get(newTask3.getId()));
		//remove tasks
		service.remove(newTask.getId());
		service.remove(newTask2.getId());
		service.remove(newTask3.getId());
		//verify tasks removed
		Assertions.assertNull(service.get(newTask.getId()));
		Assertions.assertNull(service.get(newTask2.getId()));
		Assertions.assertNull(service.get(newTask3.getId()));
	}
	@Test
	public void testDelete_WithNullElement_ThrowsIllegalArgumentException() {
		//verify delete null throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.remove(null));
	}
	@Test
	public void testDelete_WithNonExistingID_ThrowsNoSuchElementException() {
		//verify ID does not exists in service
		Assertions.assertNull(service.get(ValidId2));
		//verify removing non-existing element throws exception
		Assertions.assertThrows(NoSuchElementException.class,()->service.remove(ValidId2));
	}
	@Test
	//test delete non-existing w/ multiple elements in service
	public void testDelete_WithNonExistingId_WithMultipleElements_ThrowsNoSuchElementException() {
		//create tasks
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3,ValidName3,ValidDescription3);
		//add to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		//verify not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		Assertions.assertNotNull(service.get(newTask2.getId()));
		Assertions.assertNotNull(service.get(newTask3.getId()));
		//verify ID to check does not exists
		Assertions.assertNull(service.get("0000"));
		//verify remove non-existing element throws exception
		Assertions.assertThrows(NoSuchElementException.class,()->service.remove("0000"));
	}
	
	/// //////////////////////////////////////////////////////////////////////////////////////
	/// EDIT NAME
	/// //////////////////////////////////////////////////////////////////////////////////
	@Test
	//test edit name with 1 element
	public void testEditName_WithValidExistingElemenet_IsSuccessful() {
		//create task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add to service
		service.add(newTask);
		//verify not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		//edit name
		service.editName(newTask.getId(),ValidName2);
		//verify name edited 
		Assertions.assertEquals(ValidName2,service.get(newTask.getId()).getName());
		
	}
	@Test
	//test edit name with illegal length name
	public void testEditName_WithValidExistingElemenet_AndExceedLengthName_ThrowsIllegalArgumentException() {
		//create task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add to service
		service.add(newTask);
		//confirm not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		//verify illegal length name throws exception		
		Assertions.assertThrows(IllegalArgumentException.class, ()-> service.editName(newTask.getId(),ValidName2 + "ABC"));
		
	}
	@Test
	//test edit with multiples
	public void test_EditName_WithMultipleElements_IsSuccessful() {
		//create new tasks 
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3,ValidName3,ValidDescription3);
		//add to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		//verify not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		Assertions.assertNotNull(service.get(newTask2.getId()));
		Assertions.assertNotNull(service.get(newTask3.getId()));
		//edit names
		service.editName(newTask.getId(),"One");
		service.editName(newTask2.getId(),"Two");
		service.editName(newTask3.getId(), "Three");
		//verify edits
		Assertions.assertEquals("One",service.get(newTask.getId()).getName());
		Assertions.assertEquals("Two",service.get(newTask2.getId()).getName());
		Assertions.assertEquals("Three",service.get(newTask3.getId()).getName());
	}
	
	@Test
	//test edit will null
	public void testEditName_WithNullElement_ThrowsIllegalArgumentException() {
		//verify null throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()->service.editName(null,ValidName2));
	}
	
	@Test
	//test edit non existing
	public void testEditName_WithNonExistingElement_ThrowsNoSuchElementException() {
		//verify non existing ID
		Assertions.assertNull(service.get(ValidId2));
		//verify edit of non existing throws exception
		Assertions.assertThrows(NoSuchElementException.class,()-> service.editName(ValidId2,ValidName2));
	}
	@Test
	//test edit non existing with multiple elements
	public void testEditName_WithNonExistingId_WithMultipleElements_ThrowsNoSuchElementException() {
		//create tasks
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3,ValidName3,ValidDescription3);
		//add to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		//verify add
		Assertions.assertNotNull(service.get(newTask.getId()));
		Assertions.assertNotNull(service.get(newTask2.getId()));
		Assertions.assertNotNull(service.get(newTask3.getId()));
		//verify non existing id
		Assertions.assertNull(service.get("0000"));
		//verify edit non existing throws exception
		Assertions.assertThrows(NoSuchElementException.class,()-> service.editName("0000",ValidName2));
	}
	/// /// //////////////////////////////////////////////////////////////////////////////////////
	/// EDIT DESCRIPTIOPN
	/// //////////////////////////////////////////////////////////////////////////////////
	@Test
	//test edit description single element
	public void testEditDescription_WithValidExistingElement_IsSuccessful() {
		//create new task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add to service
		service.add(newTask);
		//verify task not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		//edit description
		service.editDescription(newTask.getId(),ValidDescription2);
		//verify edit
		Assertions.assertEquals(ValidDescription2,service.get(newTask.getId()).getDescription());
	}
	@Test
	//test edit description w/ illegal length description throws exception
	public void testEditDescription_WithExceedLengthDescription_ThrowsException() {
		//create new task
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		//add to service
		service.add(newTask);
		//verify task not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		///verify edit description w/ illegal length throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.editDescription(newTask.getId(), ValidDescription2 + "ABCDEFG"));
	}
	@Test
	//test edit w/ multiple
	public void testEditDescription_WithMultipleElements_IsSuccessful() {
		//create tasks
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3,ValidName3,ValidDescription3);
		//add to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		//verify tasks not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		Assertions.assertNotNull(service.get(newTask2.getId()));
		Assertions.assertNotNull(service.get(newTask3.getId()));
		//edit descriptions
		service.editDescription(newTask.getId(),"Test 1");
		service.editDescription(newTask2.getId(),"Test 2");
		service.editDescription(newTask3.getId(),"Test 3");
		//verify edit
		Assertions.assertEquals("Test 1",service.get(newTask.getId()).getDescription());
		Assertions.assertEquals("Test 2",service.get(newTask2.getId()).getDescription());
		Assertions.assertEquals("Test 3",service.get(newTask3.getId()).getDescription());
		
	}
	@Test
	//test null edit
	public void testEditDescription_WIthNullElement_ThrowsIllegalArgumentException() {
		//verify editing null throws exception
		Assertions.assertThrows(IllegalArgumentException.class,()-> service.editDescription(null, ValidDescription2));
		
	}
	
	@Test
	//test non existing
	public void testEditDescription_WithNonExistingElement_ThrowsNoSuchElementException() {
		//verify id does not exist
		Assertions.assertNull(service.get(ValidId2));
		//verify non existing throws exception
		Assertions.assertThrows(NoSuchElementException.class,()-> service.editDescription(ValidId2, ValidDescription2));
	}
	@Test
	//test non existing with multiple elements
	public void testEditDescription_WithNonExistingElement_WithMultipleElements_ThrowsNoSuchElementException() {
		//create tasks
		Task newTask = new Task(ValidId1,ValidName1,ValidDescription1);
		Task newTask2 = new Task(ValidId2,ValidName2,ValidDescription2);
		Task newTask3 = new Task(ValidId3,ValidName3,ValidDescription3);
		//add tasks to service
		service.add(newTask);
		service.add(newTask2);
		service.add(newTask3);
		//verify tasks not null
		Assertions.assertNotNull(service.get(newTask.getId()));
		Assertions.assertNotNull(service.get(newTask2.getId()));
		Assertions.assertNotNull(service.get(newTask3.getId()));
		//verify ID does not exist in service
		Assertions.assertNull(service.get("0000"));
		//verify edit of non existing throws exception 
		Assertions.assertThrows(NoSuchElementException.class,()-> service.editDescription("0000", ValidDescription2));
	}
}

