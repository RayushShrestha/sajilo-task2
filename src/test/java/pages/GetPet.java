package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GetPet {

    WebDriver driver;

    @FindBy(xpath = "//button[.='Allow all cookies']")
    WebElement allowCookies;

    @FindBy(xpath = "(//div[contains(.,'/pet/findByStatus')])[11]")
    WebElement get;

    @FindBy(xpath = "//button[contains(text(),'Try it out')]")
    WebElement tryItButton;

    @FindBy(xpath = "//option[.='available']")
    WebElement status;

    @FindBy(xpath = "//button[contains(text(),'Execute')]")
    WebElement exeButton;

    public GetPet(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getPet() {

        allowCookies.click();
        get.click();
        tryItButton.click();
        status.click();
        exeButton.click();

        // Example locator for response body
        String petName = driver.findElement(By.xpath("(//pre[@class='microlight'])[2]")).getText();

        return petName;
    }
}