package com.BookFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
	}
	By close = By.xpath("//span[@class='commonModal__close']");
	By roundTripButton = By.xpath("//li[@data-cy='roundTrip']");
	By sourceCity = By.id("fromCity");
	By sourceSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By destinationCity = By.id("toCity");
	By destinationSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By searchButton = By.xpath("//*[@class=\"primaryBtn font24 latoBold widgetSearchBtn \"]");
	
	public void closePopUp() throws InterruptedException{
		Thread.sleep(5000);
		driver.findElement(close).click();
		Thread.sleep(3000);
	}
	
	public void clickRoundTripButton() throws InterruptedException{
		driver.findElement(roundTripButton).click();
		Thread.sleep(1000);
	}
	
	public void enterSourceCity(String fromCity) throws InterruptedException{
		driver.findElement(sourceCity).click();
		Thread.sleep(1000);
		driver.findElement(sourceSearchBox).sendKeys(fromCity);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='"+fromCity+", India']")).click();
	}
	
	public void enterDestinationCity(String toCity) throws InterruptedException{
		driver.findElement(destinationCity).click();
		Thread.sleep(1000);
		driver.findElement(destinationSearchBox).sendKeys(toCity);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='"+toCity+", India']")).click();
	}
	
	public void selectDepartureDate() throws InterruptedException{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(300,400)","");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@aria-label='Wed Dec 30 2026']")).click();
	}
	
	public void selectReturnDate()
	{
		driver.findElement(By.xpath("//div[@aria-label='Thu Dec 31 2026']")).click();
	}
	
	public void clickSearchButton()
	{
		driver.findElement(searchButton).click();
	}
}
