
package com.qa.tests;

import org.junit.jupiter.api.Test;

import com.qa.base.BaseTest;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class LoginTest extends BaseTest {

    // TC01: Valid Login
    @Test
    public void validLoginTest() {

        System.out.println("TC01: Valid Login");

        page.navigate("https://www.saucedemo.com/");

        page.locator("#user-name")
            .fill("standard_user");

        page.locator("#password")
            .fill("secret_sauce");

        page.locator("#login-button").click();

        PlaywrightAssertions.assertThat(
            page.locator(".inventory_list")
        ).isVisible();

        System.out.println("TC01 PASSED");
    }

    // TC02: Invalid Login
    @Test
    public void invalidLoginTest() {

        System.out.println("TC02: Invalid Login");

        page.navigate("https://www.saucedemo.com/");

        page.locator("#user-name")
            .fill("wrong_user");

        page.locator("#password")
            .fill("wrong_password");

        page.locator("#login-button").click();

        PlaywrightAssertions.assertThat(
            page.locator("[data-test='error']")
        ).containsText(
            "Username and password do not match"
        );

        System.out.println("TC02 PASSED");
    }

    // TC03: Empty Login
    @Test
    public void emptyLoginTest() {

        System.out.println("TC03: Empty Login");

        page.navigate("https://www.saucedemo.com/");

        page.locator("#login-button").click();

        PlaywrightAssertions.assertThat(
            page.locator("[data-test='error']")
        ).containsText("Username is required");

        System.out.println("TC03 PASSED");
    }
}
