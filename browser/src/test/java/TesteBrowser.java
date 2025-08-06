import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.io.File;
import java.net.URISyntaxException;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TesteBrowser {
    WebDriver driver;
    ClassBy classBy = new ClassBy();

    @BeforeEach
    public void setUp() {
        String jarDir;
        try {
            File jarFile = new File(
                    TesteBrowser.class
                            .getProtectionDomain()
                            .getCodeSource()
                            .getLocation()
                            .toURI()
            );
            jarDir = jarFile.getParent();
        } catch (URISyntaxException e) {
            throw new RuntimeException("Falha ao obter diretório do JAR", e);
        }
        String driverPath = jarDir + File.separator + "msedgedriver.exe";
        System.setProperty("webdriver.edge.driver", driverPath);

        EdgeOptions options = new EdgeOptions();
        options.addArguments(
                "--incognito",
                "--disable-infobars",
                "--no-sasnbox",
                "--window-size=1366,768");
        this.driver = new EdgeDriver(options);//passar ulr
        this.driver.manage().timeouts().pageLoadTimeout(Duration.ofMinutes(1));
        this.driver.get("https://www.selenium.dev");

    }

    @Test
    public void testPesquisar() {
        try {
            Thread.sleep(5000); // Pausa por 5 segundos
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String title = this.driver.getTitle();
        assertEquals(title, this.driver.getTitle(),"Ao titulo esperado é "+title);

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(classBy.getEnglish()));

        WebElement textBox = driver.findElement(classBy.getEnglish());
        textBox.click();

        textBox = driver.findElement(classBy.getPortuguese());
        textBox.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(classBy.getFind()));

        assertEquals("Selenium automatiza navegadores. É isso!", driver.findElement(classBy.getFind()).getText(),"Ao titulo esperado é "+title);

        textBox = driver.findElement(classBy.getButtonPlaceholder());
        textBox.click();

        textBox = driver.findElement(classBy.getDocSearch());
        textBox.click();
        textBox.sendKeys("Wait");

        wait.until(ExpectedConditions.visibilityOfElementLocated(classBy.getSelect()));

        textBox = driver.findElement(classBy.getSelect());
        textBox.click();

        assertNotEquals("1","0", "são iguais e não deveria ser");

        new Actions(driver)
                .keyDown(Keys.SHIFT)
                .sendKeys("a")
                .perform();
        try {
            Thread.sleep(5000); // Pausa por 5 segundos
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterEach
    public void tearDown() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }
}
