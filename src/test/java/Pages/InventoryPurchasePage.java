package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class InventoryPurchasePage {

    WebDriver driver;

    public InventoryPurchasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // WebElement declarations for inventory purchase page
    @FindBy(id = "device-type")
    WebElement deviceTypeDropdown;

    @FindBy(id = "phone-option")
    WebElement phoneOption;

    @FindBy(id = "brand-dropdown")
    WebElement brandDropdown;

    @FindBy(id = "apple-brand")
    WebElement appleBrand;

    @FindBy(id = "storage-128gb")
    WebElement storage128GB;

    @FindBy(id = "color-dropdown")
    WebElement colorDropdown;

    @FindBy(id = "color-blue")
    WebElement blueColor;

    @FindBy(id = "quantity-input")
    WebElement quantityInput;

    @FindBy(id = "address-input")
    WebElement addressInput;

    @FindBy(id = "next-button")
    WebElement nextButton;

    @FindBy(id = "express-shipping")
    WebElement expressShipping;

    @FindBy(id = "warranty-1yr")
    WebElement oneYearWarranty;

    @FindBy(id = "discount-code")
    WebElement discountCodeInput;

    @FindBy(id = "apply-discount")
    WebElement applyButton;

    @FindBy(id = "confirm-purchase")
    WebElement confirmPurchaseButton;

    public void clickDeviceType() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(deviceTypeDropdown));
        deviceTypeDropdown.click();
    }

    public void clickPhone() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(phoneOption));
        phoneOption.click();
    }

    public void clickBrand() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(brandDropdown));
        brandDropdown.click();
    }

    public void clickApple() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(appleBrand));
        appleBrand.click();
    }

    public void select128GB() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(storage128GB));
        storage128GB.click();
    }

    public void clickColor() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(colorDropdown));
        colorDropdown.click();
    }

    public void selectBlue() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(blueColor));
        blueColor.click();
    }

    public void enterQuantity(String quantity) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(quantityInput));
        quantityInput.clear();
        quantityInput.sendKeys(quantity);
    }

    public void enterAddress(String address) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(addressInput));
        addressInput.clear();
        addressInput.sendKeys(address);
    }

    public void clickNext() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(nextButton));
        nextButton.click();
    }

    public void clickExpressShipping() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(expressShipping));
        expressShipping.click();
    }

    public void click1yrWarranty() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(oneYearWarranty));
        oneYearWarranty.click();
    }

    public void enterDiscountCode(String discountCode) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(discountCodeInput));
        discountCodeInput.clear();
        discountCodeInput.sendKeys(discountCode);
    }

    public void clickApplyButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(applyButton));
        applyButton.click();
    }

    public void clickConfirmPurchase() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(confirmPurchaseButton));
        confirmPurchaseButton.click();
    }
}
