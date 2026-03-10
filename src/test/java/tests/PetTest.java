package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.AddPet;

public class PetTest extends BaseTest {

    @Test
    public void add() {

        String data = "{\n" +
                "  \"category\": {\n" +
                "    \"id\": 1,\n" +
                "    \"name\": \"sajilo\"\n" +
                "  },\n" +
                "  \"name\": \"Buddy\",\n" +
                "  \"photoUrls\": [],\n" +
                "  \"tags\": [\n" +
                "    {\"name\": \"friendly\"},\n" +
                "    {\"name\": \"vaccinated\"}\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        AddPet pet = new AddPet(driver);
        pet.postPet(data);
    }
}