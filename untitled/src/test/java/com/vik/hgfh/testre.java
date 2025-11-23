package com.vik.hgfh;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.*;
import org.openqa.selenium.chrome.*;

import javax.swing.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.openqa.selenium.bidi.browsingcontext.Locator.xpath;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class testre {
org.openqa.selenium.WebDriver driver;

    @BeforeTest
    public void intitiseBrowser(){
        ChromeOptions chromeOptions = new ChromeOptions();
    //    chromeOptions.addArguments("--headless");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        driver.get("https://artoftesting.com/samplesiteforselenium");
    }

    @Test
    public void TextBox() throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("viks");
        Thread.sleep(6000);
    }

    @Test
    public void Hover() throws InterruptedException {
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.xpath("//button[contains(@id ,'idOfButton')]"))).build().perform();
        driver.findElement(By.xpath("//button[contains(@id ,'idOfButton')]")).click();
        Thread.sleep(6000);
        }


@Test
public void doubleClick() throws InterruptedException {
    Actions actions = new Actions(driver);
    actions.doubleClick(driver.findElement(By.xpath("//button[starts-with(@id ,'dblClkBtn')]"))).build().perform();
    Thread.sleep(6000);
    Alert alert =  (Alert)driver.switchTo().alert();
    alert.accept();
    Thread.sleep(6000);
}

    @Test
    public void rdioBtn() throws InterruptedException {
        driver.findElement(By.xpath("//input[contains(@id,\"male\") and  @value='male']")).click();
        driver.findElement(By.xpath("//input[@class='Performance']")).click();
    }

    @Test
    public void dropDownandPrintdropDown() throws InterruptedException {
       Select drop = new Select(driver.findElement(By.xpath("//select[@id='testingDropdown']")));
        drop.selectByIndex(0);
        Thread.sleep(6000);
        drop.selectByValue("Performance");
        Thread.sleep(6000);
        drop.selectByVisibleText("Manual Testing");
        Thread.sleep(6000);

        List<WebElement> ls = driver.findElements(By.xpath("//select[@id='testingDropdown']"));
        for(WebElement b : ls){
            System.out.println(b.getText());
        }
           }

    @Test
    public void alertcceptDismiss() throws InterruptedException {
        driver.findElement(By.xpath("//button[text()=\"Generate Confirm Box\"]")).click();
        Alert alert = (Alert)driver.switchTo().alert();
        alert.accept();
        Thread.sleep(6000);
        driver.findElement(By.xpath("//button[text()=\"Generate Confirm Box\"]")).click();
        Alert alert1 = (Alert)driver.switchTo().alert();
        alert1.dismiss();
    }

    @Test
    public void scrollWebPg() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("scrollBy(0,4500)");
        Thread.sleep(6000);
        js.executeScript("arguments[0].scrollIntoView(true);",driver.findElement(By.xpath("//input[@id='fname']")));
        Thread.sleep(6000);
    }

    @Test
    public void dragDrop() throws InterruptedException {
        WebElement from = driver.findElement(By.xpath("//img[@src='https://artoftesting.com/wp-content/uploads/2019/12/drag-and-drop-demo.jpg']"));
        WebElement to = driver.findElement(By.xpath("//div[@ondragover='allowDrop(event)']"));
        Actions ct = new Actions(driver);
        ct.dragAndDrop(from,to).perform();
        Thread.sleep(6000);

    }

    @Test
    public void ScreenShot() throws InterruptedException, IOException {
        TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
        File srcFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:/Users/vikas/bc.png");
        FileUtils.copyFile(srcFile,dest);
    }

    @Test
    public void checkWorkingUrl() throws InterruptedException, IOException {
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.navigate().to("https://artoftesting.com/samplesiteforselenium");
        List<WebElement> link = driver.findElements(By.tagName("a"));

        System.out.println("size of link "+ link.size());

        for(int i=0 ; i<link.size();i++){
            String url = link.get(i).getAttribute("href");
            try{
                URL url1 = new URL(url);
                HttpURLConnection httpURLConnection = (HttpURLConnection)url1.openConnection();
                httpURLConnection.setConnectTimeout(4000);
                httpURLConnection.connect();
                if(httpURLConnection.getResponseCode() == 200){
                    System.out.println("link working " +url1+ httpURLConnection.getResponseMessage());
                }
                else{
                    System.out.println("link not working"+ httpURLConnection.getResponseMessage());
                }
            }catch (Exception e){

            }
        }
    }

    @Test
    public void readDdataFromExcel() throws InterruptedException, IOException {
        FileInputStream fis = new FileInputStream("D:\\viks.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0); // Replace "Sheet1" with your sheet name
        for (Row row : sheet) {
            for (Cell cell : row) {
                System.out.print(cell + "\t");
            }
            System.out.println();
        }

        // apche poi need commons-io nd log4j-core to execute
    }

        @Test
        public void writeDataFromExcel() throws InterruptedException, IOException {

        XSSFWorkbook hssfWorkbook = new XSSFWorkbook();
        Sheet hssfSheet = hssfWorkbook.createSheet("viks");
        Row row = hssfSheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellValue("viks");
        FileOutputStream fis = new FileOutputStream("D:\\\\string_dates.xlsx");
            hssfWorkbook.write(fis);
            fis.close();
    }

    @Test
    public void dispperingText() throws InterruptedException, IOException {
        driver.get("https://www.google.com/");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("selenium"); // Example search text
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Wait for the suggestion list container to be visible (adjust locator as needed)
        WebElement suggestionListContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));
        List<WebElement> suggestions = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
        for (WebElement suggestion : suggestions) {
            String suggestionText = suggestion.getText();
            System.out.println("Suggestion: " + suggestionText);

 //         //ul[@role='listbox']/li
//        //ul = an <ul> HTML element (unordered list)
//            / = select direct children only (not nested deep).
//            li = <li> elements (list items).

        }


    }

    @Test
    public void implicitWit() throws InterruptedException, IOException {
        driver.get("https://www.google.com/");
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Wait Ended");
    }

    @Test
    public void explicitWit() throws InterruptedException, IOException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@src='https://artoftesting.com/wp-content/uploads/2019/12/drag-and-drop-demo.jpg']")));
        System.out.println("Wait Ended");
    }

    @Test
    public void fluentWit() throws InterruptedException, IOException {
        Wait wait = new FluentWait(driver).withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@src='https://artoftesting.com/wp-content/uploads/2019/12/drag-and-drop-demo.jpg']")));
        System.out.println("Wait Ended");
    }

    @Test
    public void calenderDatePicker() throws InterruptedException, IOException {
       driver.switchTo().newWindow(WindowType.TAB);
       driver.get("https://www.globalsqa.com/demo-site/datepicker/#Simple%20Date%20Picker");
       driver.switchTo().frame(driver.findElement(By.xpath("//*[@class='demo-frame' and @src='../../demoSite/practice/datepicker/default.html']")));
       WebDriverWait wit = new WebDriverWait(driver, Duration.ofSeconds(10));
       wit.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='datepicker']")));
        driver.findElement(By.xpath("//*[@id='datepicker']")).click();
        driver.findElement(By.xpath("//*[@class='ui-icon ui-icon-circle-triangle-e']")).click();
        driver.findElement(By.xpath("//*[text()='27']")).click();
        Thread.sleep(6000);

    }

    @Test
    public void getllFrmes() throws InterruptedException, IOException {
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.globalsqa.com/demo-site/datepicker/#Simple%20Date%20Picker");
        List<WebElement> bn = driver.findElements(By.xpath(("//iframe")));
        System.out.println(bn);
      //  for(int )
        bn.get(0);
        driver.switchTo().parentFrame();
        driver.switchTo().frame(1);
        driver.switchTo().newWindow(WindowType.TAB).get("");

    }

    @Test
    public void relativeLocator() throws InterruptedException, IOException {
        driver.findElement(RelativeLocator.with(By.xpath("//*[@id='idOfButton']"))
                .below(driver.findElement(By.xpath("//input[@id='fname']")))).click();
       Thread.sleep(3000);

       WebElement ele = driver.findElement(By.xpath("//*[text()=\"This is a link\"]"));
       driver.findElement(RelativeLocator.with(By.id("fname")).below(ele)).sendKeys("frgrt");

       Thread.sleep(3000);


    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }

}
