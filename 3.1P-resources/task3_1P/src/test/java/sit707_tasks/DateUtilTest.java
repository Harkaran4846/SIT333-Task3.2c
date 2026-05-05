package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

/**
 * SIT333 Task 3.2C
 * Equivalence Class Testing using JUnit
 */
public class DateUtilTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "225592531";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Harkaran Singh Khokhar";
		Assert.assertNotNull("Student name is null", studentName);
	}

	/*
	 * Existing January sample test cases
	 */

	@Test
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		DateUtil date = new DateUtil(31, 1, 2024);
		System.out.println("testMaxJanuary31ShouldIncrementToFebruary1 > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		DateUtil date = new DateUtil(31, 1, 2024);
		System.out.println("testMaxJanuary31ShouldDecrementToJanuary30 > Before: " + date);
		date.decrement();
		System.out.println("After: " + date);

		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
		DateUtil date = new DateUtil(1, 1, 2024);
		System.out.println("testMinJanuary1ShouldIncrementToJanuary2 > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testMinJanuary1ShouldDecrementToDecember31PreviousYear() {
		DateUtil date = new DateUtil(1, 1, 2024);
		System.out.println("testMinJanuary1ShouldDecrementToDecember31PreviousYear > Before: " + date);
		date.decrement();
		System.out.println("After: " + date);

		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	/*
	 * Equivalence Class Testing for Day
	 * D1: Day between 1 and 28
	 * D2: Day 29
	 * D3: Day 30
	 * D4: Day 31
	 */

	@Test
	public void testD1DayBetween1And28ShouldIncrementNormally() {
		DateUtil date = new DateUtil(15, 3, 2021);
		System.out.println("testD1DayBetween1And28ShouldIncrementNormally > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	@Test
	public void testD2Day29InThirtyDayMonthShouldIncrementToDay30() {
		DateUtil date = new DateUtil(29, 4, 2021);
		System.out.println("testD2Day29InThirtyDayMonthShouldIncrementToDay30 > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(4, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	@Test
	public void testD3Day30InThirtyDayMonthShouldIncrementToNextMonth() {
		DateUtil date = new DateUtil(30, 4, 2021);
		System.out.println("testD3Day30InThirtyDayMonthShouldIncrementToNextMonth > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(5, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	@Test
	public void testD4Day31InThirtyOneDayMonthShouldIncrementToNextMonth() {
		DateUtil date = new DateUtil(31, 3, 2021);
		System.out.println("testD4Day31InThirtyOneDayMonthShouldIncrementToNextMonth > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(4, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	/*
	 * Equivalence Class Testing for Month
	 * M1: 30-day month
	 * M2: 31-day month
	 * M3: February
	 */

	@Test
	public void testThirtyDayMonthShouldMoveToNextMonthAfterDay30() {
		DateUtil date = new DateUtil(30, 6, 2021);
		System.out.println("testThirtyDayMonthShouldMoveToNextMonthAfterDay30 > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(7, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	@Test
	public void testThirtyOneDayMonthShouldMoveToNextMonthAfterDay31() {
		DateUtil date = new DateUtil(31, 7, 2021);
		System.out.println("testThirtyOneDayMonthShouldMoveToNextMonthAfterDay31 > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(8, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	@Test
	public void testFebruaryNonLeapYearShouldMoveFrom28FebTo1March() {
		DateUtil date = new DateUtil(28, 2, 2021);
		System.out.println("testFebruaryNonLeapYearShouldMoveFrom28FebTo1March > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	@Test
	public void testFebruaryLeapYearShouldMoveFrom28FebTo29Feb() {
		DateUtil date = new DateUtil(28, 2, 2020);
		System.out.println("testFebruaryLeapYearShouldMoveFrom28FebTo29Feb > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2020, date.getYear());
	}

	@Test
	public void testLeapYearFebruary29ShouldMoveTo1March() {
		DateUtil date = new DateUtil(29, 2, 2020);
		System.out.println("testLeapYearFebruary29ShouldMoveTo1March > Before: " + date);
		date.increment();
		System.out.println("After: " + date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2020, date.getYear());
	}

	/*
	 * Equivalence Class Testing for Year
	 * Y1: Leap year
	 * Y2: Non-leap year
	 */

	@Test
	public void testLeapYearDecrementFrom1MarchShouldReturn29February() {
		DateUtil date = new DateUtil(1, 3, 2020);
		System.out.println("testLeapYearDecrementFrom1MarchShouldReturn29February > Before: " + date);
		date.decrement();
		System.out.println("After: " + date);

		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2020, date.getYear());
	}

	@Test
	public void testNonLeapYearDecrementFrom1MarchShouldReturn28February() {
		DateUtil date = new DateUtil(1, 3, 2021);
		System.out.println("testNonLeapYearDecrementFrom1MarchShouldReturn28February > Before: " + date);
		date.decrement();
		System.out.println("After: " + date);

		Assert.assertEquals(28, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2021, date.getYear());
	}

	/*
	 * Invalid date equivalence class tests
	 */

	@Test(expected = RuntimeException.class)
	public void testInvalidDay31InThirtyDayMonthShouldThrowException() {
		System.out.println("testInvalidDay31InThirtyDayMonthShouldThrowException");
		new DateUtil(31, 4, 2021);
	}

	@Test(expected = RuntimeException.class)
	public void testInvalidFebruary29InNonLeapYearShouldThrowException() {
		System.out.println("testInvalidFebruary29InNonLeapYearShouldThrowException");
		new DateUtil(29, 2, 2021);
	}
}