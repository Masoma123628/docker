import com.microsoft.playwright.*;
import org.testng.annotations.Test;

public class DockerTest2 extends BaseTest{
    @Test
    public void check2(){
        page.navigate("https://www.saucedemo.com/");
            page.locator("#user-name").fill("standard_user");  // Replace "user_name" with the correct selector
            page.locator("#password").fill("secret_sauce");
            page.locator("#login-button").click();
            page.waitForTimeout(5000);
    }
}