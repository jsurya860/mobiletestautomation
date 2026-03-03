import com.google.gson.stream.JsonReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import org.json.simple.JSONArray;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import utils.JSONReader;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;

import static utils.JSONReader.getJsonArray;

public class MobileTests {
private final String url = JSONReader.getTestData("url");

    public MobileTests() throws IOException, ParseException {
    }

    public static void main(String[] args) throws InterruptedException, IOException, ParseException {
        // set desired capabilities for the Android device
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        desiredCapabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "Medium Phone API 36.1");
        desiredCapabilities.setCapability(MobileCapabilityType.PLATFORM_VERSION, "16");
        desiredCapabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
        desiredCapabilities.setCapability(MobileCapabilityType.APP, "C:/Users/hites/Downloads/proverbial_android.apk");
        desiredCapabilities.setCapability("appium:newCommandTimeout", 3600);
        desiredCapabilities.setCapability("appium:connectHardwareKeyboard", true);

        // Create an instance for the Appium driver
        AppiumDriver<MobileElement> driver = null;
        try {
            driver = new AndroidDriver<>(new URL("http://localhost:4723"), desiredCapabilities);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

// Perform action on the app.

        JSONArray jsonArray= getJsonArray("languages");
        Iterator<String> iterator = jsonArray.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

        //click on the geolocation
        MobileElement geoLocationElement = driver.findElementById("com.lambdatest.proverbial:id/geoLocation");
        geoLocationElement.click();
        System.out.println("geolocation is clicked");
        Thread.sleep(10000);

//validate Find is present
        MobileElement findButton = driver.findElementById("com.lambdatest.proverbial:id/find");
        Assert.assertEquals(findButton.isDisplayed(), true, "Find button is not displayed");
        Thread.sleep(10000);
        System.out.println("find button is present");

//enter the url as google.com
        MobileElement editURL = driver.findElementById("com.lambdatest.proverbial:id/url");
//        editURL.sendKeys("https://www.google.com/");
        editURL.sendKeys(JSONReader.getTestData("url"));
        System.out.println("entered the URL");
        Thread.sleep(10000);

//click on find button
        findButton.click();
        System.out.println("findbutton is clicked");
        Thread.sleep(10000);

// validate the logo
      MobileElement logo = driver.findElementByXPath("//android.widget.Image[@text=\"Google\"]");
      Assert.assertEquals(logo.isDisplayed(), true, "logo is not displayed");
        Thread.sleep(1000);
        System.out.println("logo is present");

// Quit the driver and close the app
    driver.quit();
    }
}