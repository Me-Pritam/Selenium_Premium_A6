package taskpackage;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

public class WritingYoutubeNameAndCommentInExcel
{
    public static void main(String[] args) {

        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

            Workbook workbook = WorkbookFactory.create(fis);

            Sheet newSheet = workbook.createSheet("YouTubeComments");

            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://www.youtube.com/");

            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='search_query']")))
                    .sendKeys("the rose instrumental", Keys.ENTER);

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@aria-label,'The Rose (Instrumental)')]")))
                    .click();

            Actions action = new Actions(driver);

            action.scrollToElement(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h2[@id='count']"))))
                    .scrollByAmount(0,1000)
                    .perform();

            Thread.sleep(2000);

            List<WebElement> allComments = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ytd-comment-view-model[@id='comment']/descendant::div[@id='body']")));

            for(int i=0;i<10;i++)
            {
                Row newRow = newSheet.createRow(i);


               WebElement commentBox = allComments.get(i);

               String userName = commentBox.findElement(By.xpath("./descendant::div[@id='header-author']/child::h3")).getText();
               String comment = commentBox.findElement(By.xpath("./descendant::yt-attributed-string[@id='content-text']")).getText();

               newRow.createCell(0).setCellValue(userName);
               newRow.createCell(1).setCellValue(comment);

            }

            FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

            workbook.write(fos);

            workbook.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
