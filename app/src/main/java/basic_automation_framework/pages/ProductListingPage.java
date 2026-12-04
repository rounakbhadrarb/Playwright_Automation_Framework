package basic_automation_framework.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;


public class ProductListingPage {
    private final Page page;

    public ProductListingPage(Page page) {
        this.page = page;
    }

    public Locator getproductCards(){
        return page.locator(".product-card");
    }

    public void searchProduct(String productName) {
        page.getByPlaceholder("Search").fill(productName);
        page.getByPlaceholder("Search").click();
    }

    public void addProductToCart(String productName) {
        Locator productCard = getproductCards().filter(new Locator.FilterOptions().setHasText(productName));
        productCard.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to Cart")).click();
    }

    public int getProductCount() {
        return getproductCards().count();
    }

}