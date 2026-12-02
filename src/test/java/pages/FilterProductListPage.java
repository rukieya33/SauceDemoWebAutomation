package pages;

import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

@DefaultUrl("https://www.saucedemo.com/inventory.html")
public class FilterProductListPage extends PageObject {

    @FindBy(className = "product_sort_container")
    WebElement productSortContainer;

    @FindBy(className = "inventory_list")
    WebElement inventoryList;

    public void setFilterOption(String filter){
        Select select = new Select(productSortContainer);
        select.selectByVisibleText(filter);
    }

    public List<String> getListOfFilteredProducts(String sortBy){
        List<String> list = new ArrayList<>();
        for(WebElement element : inventoryList.findElements(By.className("inventory_item"))) {
            if (sortBy.equals("Naming")) {
                list.add(element.findElement(By.className("inventory_item_name")).getText());
            } else {
                list.add(element.findElement(By.className("inventory_item_price")).getText());
            }
        }
        return list;
    }

}
