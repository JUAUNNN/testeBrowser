import org.openqa.selenium.By;

public class ClassBy {

    private By english = By.xpath("//div[a[text()='English']]");
    private By portuguese = By.xpath("//ul/li[a[text()='Português (Brasileiro)']]");
    private By find = By.xpath("//div/h1[contains(text(),'Selenium automatiza')]");
    private By  buttonPlaceholder = By.xpath("//span[@class='DocSearch-Button-Placeholder' ][1]");
    private By docSearch = By.xpath("//input[@class='DocSearch-Input']");
    private By select = By.xpath("//span[mark[text()='Wait'] and text()='ing with Expected Conditions']");
    private By mouse = By.id("mouse-tracker");
    private  By localition = By.id("relative-location");
    private By mouseNome = By.xpath("//div[@class='td-content']");

    public By getEnglish() {
        return this.english;
    }
    public By getPortuguese() {
        return this.portuguese;
    }

    public By getFind() {
        return this.find;
    }

    public By getButtonPlaceholder() {
        return this.buttonPlaceholder;
    }
    public By getDocSearch() {
        return this.docSearch;
    }

    public By getSelect() {
        return this.select;
    }

    public By getMouse() {
        return mouse;
    }

    public By getLocalition() {
        return localition;
    }

    public By getMouseNome() {
        return mouseNome;
    }
}
