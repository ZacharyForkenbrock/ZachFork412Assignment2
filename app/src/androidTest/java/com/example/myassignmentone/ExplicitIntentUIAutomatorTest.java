package com.example.myassignmentone;

import static androidx.test.platform.app.InstrumentationRegistry.getInstrumentation;
import static org.junit.Assert.assertTrue;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.UiObject;
import androidx.test.uiautomator.UiSelector;
import androidx.test.uiautomator.UiObjectNotFoundException;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ExplicitIntentUIAutomatorTest {

    private UiDevice device;

    @Before
    public void setup() {
        device = UiDevice.getInstance(getInstrumentation());
        device.pressHome();
    }

    @Test
    public void testExplicitIntentActivity() throws UiObjectNotFoundException {
        // 1. Open your app
        UiObject appIcon = device.findObject(new UiSelector().text("MyAssignmentOne"));
        appIcon.click();

        // 2. Click start activity explicitly button
        UiObject button = device.findObject(new UiSelector().text("Start Activity Explicitly"));
        button.click();

        // 3. Verify challenge text appears
        boolean found = device.findObject(new UiSelector().textContains("Uploading projects to GitHub")).exists()
                || device.findObject(new UiSelector().textContains("Coding on Android Studio")).exists()
                || device.findObject(new UiSelector().textContains("Waiting for app to run")).exists();

        assertTrue("Challenge text not found!", found);
    }
}