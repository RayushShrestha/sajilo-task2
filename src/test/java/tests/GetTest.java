package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.GetPet;

public class GetTest extends BaseTest {

	@Test
	public void get() {

		GetPet getList = new GetPet(driver);

		String actualPet = getList.getPet();
		String expectedPet = PetTest.petName;
		Assert.assertTrue(actualPet.contains(expectedPet), "Pet name not found in response");

	}

}