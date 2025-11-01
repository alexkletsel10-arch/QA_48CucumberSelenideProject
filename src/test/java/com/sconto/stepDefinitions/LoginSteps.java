package com.sconto.stepDefinitions;

import com.codeborne.selenide.Selenide;
import com.sconto.pages.HomePage;
import com.sconto.pages.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class LoginSteps {
    HomePage home;
    LoginPage login;

    @And("User enter valid data")
    public void enter_valid_data(){
        login = Selenide.page(LoginPage.class);
        login.enterData("tes2@gmail.com","?q7v2W!XrwdWYvQ");
    }
    @And("User clicks on Anmelden button")
    public void clicks_on_Anmelden_button(){
        login.clickOnAnmeldenButton();

    }
    @And("User clicks on User icon")
    public void clicks_on_User_icon(){
        home = Selenide.page(HomePage.class);
       // home.clickOnUserLogin();

    }
    @Then("User verifies his name")
    public void verifies_his_name(){
       // login.verifyName("");
    }

    @And("User enter invalid email and valid password")
    public void enter_invalid_email_and_valid_password(DataTable table){
        login = Selenide.page(LoginPage.class);
        login.enterWrongData(table);

    }
    @Then("User verifies error message")
    public void verify_error_message(){
        login.errorMessageDisplayed();


    }


}
