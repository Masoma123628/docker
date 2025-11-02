import org.testng.annotations.*;



public class DockerTest1 extends BaseTest{
    @Test
    public void check() {
        page.navigate("https://www.saucedemo.com/");
        page.locator("#user-name").fill("standard_user");
        page.locator("#password").fill("secret_sauce");
        page.waitForTimeout(3000);
        page.locator("#login-button").click();
        page.waitForTimeout(5000);
    }

}
