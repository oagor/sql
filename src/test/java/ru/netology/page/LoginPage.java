package ru.netology.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    private final SelenideElement loginField = $("[data-test-id='login'] input");
    private final SelenideElement passwordField = $("[data-test-id='password'] input");
    private final SelenideElement continueButton = $("[data-test-id='action-login']");
    private final SelenideElement errorNotification = $("[data-test-id='error-notification']");

    public LoginPage() {
        open("http://localhost:9999");
    }

    public VerificationPage validLogin(String login, String password) {
        loginField.setValue(login);
        passwordField.setValue(password);
        continueButton.click();
        return new VerificationPage();
    }

    public void invalidLogin(String login, String password) {
        loginField.setValue(login);
        passwordField.setValue(password);
        continueButton.click();
    }

    public SelenideElement getErrorNotification() {
        return errorNotification;
    }
}