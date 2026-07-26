package uiStore;

import org.openqa.selenium.By;

public class HomePageLocators {
	
	public By laptop=By.xpath("//a[@onclick=\"byCat('notebook')\"]");
	public By macBookPro=By.xpath("(//a[@href=\"prod.html?idp_=15\"])[2]");
	public By addToCart=By.xpath("//a[@onclick=\"addToCart(15)\"]");
	public By cart=By.id("cartur");
	public By placeOrder=By.xpath("//button[@class=\"btn btn-success\"]");
	public By name=By.id("name");
	public By country=By.id("country");
	public By city=By.id("city");
	public By card=By.id("card");
	public By month=By.id("month");
	public By year=By.id("year");
	public By purchase=By.xpath("//button[@onclick=\"purchaseOrder()\"]");
	public By ok=By.xpath("//button[text()=\"OK\"]");
	
	

}
