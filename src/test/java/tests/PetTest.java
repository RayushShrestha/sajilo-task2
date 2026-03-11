package tests;

import java.util.Random;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.AddPet;

public class PetTest extends BaseTest {

	public static String petName = "Buddy" + (int)(Math.random()*1000); 
    @Test
    public void add() {

        String data = "{\n" +
                "  \"category\": {\n" +
                "    \"name\": \"sajilo\"\n" +
                "  },\n" +
                "  \"name\": \"" + petName + "\",\n" +
                "  \"photoUrls\": [],\n" +
                "  \"tags\": [\n" +
                "    {\"name\": \"friendly\"},\n" +
                "    {\"name\": \"vaccinated\"}\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        AddPet pet = new AddPet(driver);
        pet.postPet(data);
        System.out.println(petName);
    }
}