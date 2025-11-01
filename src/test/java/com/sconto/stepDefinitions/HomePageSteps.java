package com.sconto.stepDefinitions;

import com.codeborne.selenide.Selenide;
import com.sconto.pages.HomePage;
import com.sconto.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class HomePageSteps {

    HomePage home;
    LoginPage login;

    @Given("User is on HomPage")
    public void is_on_HomePage(){
        home = open("https://www.sconto.de/",HomePage.class);
        getWebDriver().manage().window().maximize();
        home.acceptCookies();
    }
    @When("User click on login icon")
    public void click_on_login_icon(){
        home.clickOnLoginIcon();

    }
    @Then("User verifies login form is displayed")
    public void verify_Login_form_is_displayed(){
       login = Selenide.page(LoginPage.class);
       login.verifyLoginTitle();
    }
}
