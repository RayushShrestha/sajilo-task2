package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddPet {

    WebDriver driver;
    Actions actions;

    @FindBy(xpath = "//button[.='Allow all cookies']")
    WebElement allowCookies;

    @FindBy(xpath = "(//div[@class='opblock-summary-path-description-wrapper'])[2]")
    WebElement post;

    @FindBy(xpath = "//button[contains(text(),'Try it out')]")
    WebElement tryItButton;

    @FindBy(xpath = "//textarea")
    WebElement fillData;

    @FindBy(xpath = "//button[contains(text(),'Execute')]")
    WebElement exeButton;

    public AddPet(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        actions = new Actions(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void postPet(String data) {

        allowCookies.click();

        post.click();

        tryItButton.click();

        fillData.clear();
        fillData.sendKeys(data);

        exeButton.click();
    }
}