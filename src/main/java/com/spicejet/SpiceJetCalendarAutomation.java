package com.spicejet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpiceJetCalendarAutomation {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		WebDriver wd=new ChromeDriver();
		wd.get("https://www.spicejet.com/");
		wd.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(wd,Duration.ofSeconds(30));
		
		By fromCity=By.xpath("//div[text()='From']/following-sibling::div/input");
		WebElement fromCityText=wait.until(ExpectedConditions.visibilityOfElementLocated(fromCity));
		fromCityText.sendKeys("Mum");
		
		By toCity=By.xpath("//div[text()='To']/following-sibling::div/input");
		WebElement toCityText=wait.until(ExpectedConditions.visibilityOfElementLocated(toCity));
		toCityText.sendKeys("Pun");
		
		By calendarPickerLocator=By.xpath("//div[@data-testid='undefined-calendar-picker']");
		WebElement calendarPicker=wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));
		
		By nextButtonLocator=By.xpath(".//*[local-name()='svg' and @data-testid='svg-img']");
		WebElement nextButton=calendarPicker.findElement(nextButtonLocator);
		nextButton.click();

		LocalDate localDate=LocalDate.now();
		localDate=localDate.plusMonths(2);
		String month=localDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int year=localDate.getYear();
		System.out.println(month);
		System.out.println(year);
		
		//Thread.sleep(3000);
		By monthCalendarLocator=By.xpath("//div[@data-testid=\"undefined-month-" + month + "-" + year + "\"]");
		WebElement monthCalendar=wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));
		
		By dateLocator=By.xpath(".//div[contains(text(),'17')]");
		monthCalendar.findElement(dateLocator).click();
		
		}

}
