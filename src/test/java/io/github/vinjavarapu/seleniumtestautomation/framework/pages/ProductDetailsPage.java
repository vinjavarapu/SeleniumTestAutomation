package io.github.vinjavarapu.seleniumtestautomation.framework.pages;

import io.github.vinjavarapu.seleniumtestautomation.framework.base.BasePage;
import io.github.vinjavarapu.seleniumtestautomation.framework.reporting.TestStepReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page object for SauceDemo's single-product detail view. */
public class ProductDetailsPage extends BasePage {
    private final By name = By.cssSelector(".inventory_details_name");
    private final By description = By.cssSelector(".inventory_details_desc");
    private final By price = By.cssSelector(".inventory_details_price");
    private final By image = By.cssSelector(".inventory_details_img");
    private final By backToProductsButton = By.id("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        visibleElement(name);
        TestStepReporter.record("Product details page is displayed");
    }

    public String getName() {
        return readText(name);
    }

    public String getDescription() {
        return readText(description);
    }

    public String getPrice() {
        return readText(price);
    }

    public boolean isImageVisible() {
        return isVisible(image);
    }
    public boolean isImageLoaded() {
        visibleElement(image);
        wait.until(currentDriver -> Boolean.parseBoolean(
                currentDriver.findElement(image).getDomProperty("complete")));
        return isImageLoaded(driver.findElement(image));
    }
    public void backToProducts() {
        click(backToProductsButton, "Returning to products from details page");
        waitForUrlContains("inventory.html");
    }
}
