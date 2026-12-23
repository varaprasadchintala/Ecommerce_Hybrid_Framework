package mobile;

import org.openqa.selenium.remote.DesiredCapabilities;

public class MobileBase {

    public static DesiredCapabilities getAndroidCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("platformVersion", "14.0");
        caps.setCapability("deviceName", "Pixel_7_Emulator");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("appPackage", "com.ecommerce.app");
        caps.setCapability("appActivity", "com.ecommerce.app.MainActivity");
        return caps;
    }
}
