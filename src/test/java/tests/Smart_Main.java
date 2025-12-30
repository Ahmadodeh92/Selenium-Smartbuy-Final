package tests;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import base.BaseClass;
import cheatSheet.CheatSheet;


public class Smart_Main extends BaseClass {
	

	@Ignore
	@Test
	public void assertionsTest() {

		// --- 1. Assert URL (The most reliable initial assertion) ---
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("smartbuy-me.com"), "URL should contain 'smartbuy-me.com'.");
		System.out.println("✅ URL contains 'smartbuy-me.com' (Initial check passed).");

		// --- 2. Assert that page title is correct ---
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, "SmartBuy", "The page title is incorrect.");
		System.out.println("✅ Page title is 'SmartBuy'");

		// --- 3. Assert that the main banner is visible ---
		WebElement mainBanner = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("header[role='banner']")));
		Assert.assertTrue(mainBanner.isDisplayed(), "The main banner should be visible.");
		System.out.println("✅ Main banner is visible");

		// --- 4. Assert that the footer contains 'CONTACT US' (Strict Uppercase Match)
		// ---
		// Locate the span using XPath
		WebElement contactUsElement = driver.findElement(By.xpath("//span[normalize-space()='Contact US']"));

		// Get the text
		String actualText = contactUsElement.getText().trim();

		// Print the text (optional)
		System.out.println("✅ " + actualText + " is visible");

		// Assert that the text strictly matches "CONTACT US" (case-insensitive can be
		// added if needed)
		Assert.assertEquals(actualText, "CONTACT US", "Footer text must strictly match 'CONTACT US'.");

		// --- 5. Assert that the search bar is present ---
		WebElement searchBar = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Search...']")));
		Assert.assertTrue(searchBar.isDisplayed(), "The search bar should be visible.");
		System.out.println("✅ Search bar is visible");

		// --- 6. Assert that the shopping cart icon is visible ---
		WebElement cartIcon = driver.findElement(By.cssSelector(".header__cart-icon .icon-state__primary"));
		Assert.assertTrue(cartIcon.isDisplayed(), "The shopping cart icon should be visible.");
		System.out.println("✅ Shopping cart icon is visible");

		// --- 7. Assert that the promotional banner is visible ---
		WebElement promoBanner = driver.findElement(By.cssSelector(".slideshow__image"));
		Assert.assertTrue(promoBanner.isDisplayed(), "The promotional banner should be visible.");
		System.out.println("✅ Promotional banner is visible");

		// --- 8. Assert "Featured Products", "Promotions", "New Arrivals", "Trending
		// Now", "Shop By Category", "Shop By Brand" is Visible ---

		// -------------------------
		// 1️⃣ Assert "Featured Products" heading is visible
		// -------------------------
		WebElement featuredProducts = driver.findElement(By.xpath("//h2[normalize-space()='Featured Products']"));
		Assert.assertTrue(featuredProducts.isDisplayed(), "'Featured Products' heading should be visible.");
		System.out.println("✅ 'Featured Products' heading is visible");

		// -------------------------
		// 2️⃣ Assert "Promotions" heading is visible
		// -------------------------
		WebElement promotions = driver.findElement(By.xpath("//h2[normalize-space()='Promotions']"));
		Assert.assertTrue(promotions.isDisplayed(), "'Promotions' heading should be visible.");
		System.out.println("✅ 'Promotions' heading is visible");

		// -------------------------
		// 3️⃣ Assert "New Arrivals" heading is visible
		// -------------------------
		WebElement newArrivals = driver.findElement(By.xpath("//h2[normalize-space()='New Arrivals']"));
		Assert.assertTrue(newArrivals.isDisplayed(), "'New Arrivals' heading should be visible.");
		System.out.println("✅ 'New Arrivals' heading is visible");

		// -------------------------
		// 4️⃣ Assert "Trending Now" heading is visible
		// -------------------------
		WebElement trendingNow = driver.findElement(By.xpath("//h2[normalize-space()='Trending Now']"));
		Assert.assertTrue(trendingNow.isDisplayed(), "'Trending Now' heading should be visible.");
		System.out.println("✅ 'Trending Now' heading is visible");

		// -------------------------
		// 5️⃣ Assert "Shop By Category" heading is visible
		// -------------------------
		WebElement shopByCategory = driver.findElement(By.xpath("//h2[normalize-space()='Shop By Category']"));
		Assert.assertTrue(shopByCategory.isDisplayed(), "'Shop By Category' heading should be visible.");
		System.out.println("✅ 'Shop By Category' heading is visible");
	}

	// -------------------------------------------------------------End Of
	// Assertions-------------------------------------------------------------------------------
	// ----------------------------------------------Logs SmartBuy items below 100
	// JOD using
	// .then()----------------------------------------------------------------

	@Ignore
	@Test
	public void logSmartBuyItemsBelow100JOD() {

	    // -------------------------
	    // 1️⃣ Visit homepage
	    // -------------------------
	    driver.get("https://smartbuy-me.com/");

	    // -------------------------
	    // 2️⃣ Navigate to Featured Products
	    // -------------------------
	    By featuredLink = By.cssSelector(".section__action-link.link[href='/collections/featured-products']");
	    WebElement featured = wait.until(ExpectedConditions.elementToBeClickable(featuredLink));
	    featured.click();
	    System.out.println("✅ Navigated to Featured Products");

	    // -------------------------
	    // 3️⃣ Locate all product cards
	    // -------------------------
	    List<WebElement> products = wait
	            .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-item__info")));

	    // -------------------------
	    // 4️⃣ Iterate through each product and log items below 100 JOD
	    // -------------------------
	    for (WebElement product : products) {
	        try {
	            // --- Get product name ---
	            WebElement nameEl = product.findElement(By.cssSelector(".product-item__title.text--strong.link"));
	            String itemName = nameEl.getText().trim();

	            // --- Get price element ---
	            WebElement priceEl = product.findElement(By.cssSelector("span.price"));
	            String fullText = priceEl.getText().trim(); // e.g., "Sale price44.980 JOD"
	            String priceText = fullText.replaceAll("Sale price", "").trim(); // "44.980 JOD"

	            if (priceText.isEmpty())
	                continue; // skip products without price

	            // --- Convert to numeric value ---
	            double numericPrice = Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));

	            if (numericPrice < 100) {
	                // --- Print clean format with 3 decimal places ---
	                String formattedPrice = String.format("%.3f", numericPrice);
	                System.out.println("(" + itemName + ", " + formattedPrice + " JOD)");
	            }

	        } catch (Exception e) {
	            // Skip items missing title or price
	            System.out.println("⚠ Skipped a product due to missing name or price");
	        }
	    }

	    // -------------------------
	    // 5️⃣ Print all items with index
	    // -------------------------
	    for (int i = 0; i < products.size(); i++) {
	        WebElement item = products.get(i);
	        String name = item.getText().trim(); // you can also extract child element if needed
	        System.out.println((i + 1) + ": " + name);
	    }

	    System.out.println("✅ Finished logging all SmartBuy items below 100 JOD");
	}


//-----------------------------------------------------------End of "logSmartBuyItemsBelow100JOD"--------------------------------------------------------------------
//-------------------------------------------------------------------------------------------------------------------------------------------------------------------
//------------------------------------------------------------------- Random Pick & Assert---------------------------------------------------------------------------

	@Ignore
	@Test
	public void logFirstFeaturedItemAndAssertXiaomi() {

		// -------------------------
		// 1️⃣ Visit homepage
		// -------------------------
		driver.get("https://smartbuy-me.com/");

		// -------------------------
		// 2️⃣ Navigate to Featured Products
		// -------------------------
		WebElement featuredLink = wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector(".section__action-link.link[href='/collections/featured-products']")));
		featuredLink.click();
		System.out.println("✅ Clicked Featured Products link");

		// -------------------------
		// 3️⃣ Get the first product card text
		// -------------------------
		WebElement firstProduct = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='collection']:nth-child(1)")));
		String firstItemText = firstProduct.getText().trim();
		System.out.println("First item text: " + firstItemText);

		// -------------------------
		// 4️⃣ Assert that the first product includes 'Xiaomi'
		// -------------------------
		Assert.assertTrue(firstItemText.contains("Xiaomi"), "First item text should include 'Xiaomi'");
		System.out.println("✅ Assertion passed: First item text includes 'Xiaomi'");
	}

//-------------------------------------------------------------------End of Random Pick & Assert-----------------------------------------------------------------------
//*********************************************************************************************************************************************************************
//------------------------------------------------------------------ Start : sortItemsAndLogIndex ---------------------------------------------------------------------

	@Ignore
	@Test
	public void sortItemsAndLogIndex() {

		// -------------------------
		// 1️⃣ Visit homepage
		// -------------------------
		driver.get("https://smartbuy-me.com/");
		System.out.println("✅ Opened homepage");

		// -------------------------
		// 2️⃣ Navigate to Featured Products
		// -------------------------
		WebElement featuredLink = wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector(".section__action-link.link[href='/collections/featured-products']")));
		featuredLink.click();
		System.out.println("✅ Clicked Featured Products link");

		// -------------------------
		// 3️⃣ Locate all product items
		// -------------------------
		List<WebElement> items = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.cssSelector(".product-item.product-item--vertical")));
		System.out.println("✅ Found " + items.size() + " product items");

		// -------------------------
		// 4️⃣ Iterate through each product and log its price with index
		// -------------------------
		for (int i = 0; i < items.size(); i++) {
			WebElement item = items.get(i);
			try {
				WebElement priceEl = item.findElement(By.cssSelector(".price.price--highlight"));
				String priceText = priceEl.getText().trim();
				System.out.println("Item " + priceText + " | Index: " + i);
			} catch (Exception e) {
				// If item has no price, skip
				System.out.println("⚠ Skipped item " + (i + 1) + ": No highlighted price");
			}
		}
	}


//-----------------------------------------------------------End of "SortItems And Log Index"------------------------------------------------------------------------
//*******************************************************************************************************************************************************************

	@Test
	
	public void combinePricesAfterDiscount() {
		
		System.out.println("=== Starting Combine Prices After Discount Test ===");
		
		// -------------------------
		// 1️⃣ Visit homepage
		// -------------------------
		driver.get("https://smartbuy-me.com/");
		System.out.println("Stopping all tests here");
		
		
		
		
		
	}
		
	
		
		
		
}
	//Paste combine prices test (combinePricesAfterDiscount) here
	
// ------------------------------------------END "Combine all prices after discount and log the total price on certain page"  ----------------------------------------

//*******************************************************************************************************************************************************************
//--------------------------------------------- Start "Collect all Prices on the (Promotions) page and sum them up"--------------------------------------------------
	
	// Paste (openSmartBuySelect48AndSumPrices) Test HERE

	//******************************************************************Sum Prices Using diffirent Method *************************************************************
	
	// Paste  (sumPricesUsingAnotherMethod) Code here
	
	//---------------------test test----22222-------------------------------------------------------------------------------------------------------------

// ------------------------------------------------------- Start logFirst3AlphabetsAndDiscountedPrice Code -------------------------------------------------------------


	

//        driver.get(BASE_URL); // Go back to the homepage 
//
//        System.out.println("Assertions test completed successfully.");
	
	