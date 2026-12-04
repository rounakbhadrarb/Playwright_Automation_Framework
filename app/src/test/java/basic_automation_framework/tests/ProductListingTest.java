package basic_automation_framework.tests;

import basic_automation_framework.base.BaseTest;
import basic_automation_framework.pages.ProductListingPage;
import org.testng.annotations.Test;

public class ProductListingTest extends BaseTest {

    @Test
    public void testProductListing() {
        ProductListingPage productListingPage = new ProductListingPage(page);
        productListingPage.searchProduct("Desk Lamp");
        productListingPage.addProductToCart("Desk Lamp");
    }

}
