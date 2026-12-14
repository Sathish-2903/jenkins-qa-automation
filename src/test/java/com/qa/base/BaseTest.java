
package com.qa.base;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import com.microsoft.playwright.*;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeEach
    public void setUp() {

        System.out.println("Starting browser...");

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions()
                .setHeadless(true)
        );

        context = browser.newContext();

        page = context.newPage();

        System.out.println("Browser started successfully");
    }

    @AfterEach
    public void tearDown() {

        System.out.println("Closing browser...");

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }

        System.out.println("Browser closed successfully");
    }
}
