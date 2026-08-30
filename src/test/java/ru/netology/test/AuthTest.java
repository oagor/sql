package ru.netology.test;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.data.SQLHelper;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;
import ru.netology.page.VerificationPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class AuthTest {

    @AfterEach
    void tearDownEach() {
        closeWebDriver();
    }

    @Test
    void shouldLoginWithValidCredentials() {
        DataHelper.UserData user = DataHelper.getValidUser();

        LoginPage loginPage = new LoginPage();
        VerificationPage verificationPage = loginPage.validLogin(user.getLogin(), user.getPassword());

        String code = SQLHelper.getAuthCode(user.getLogin());

        DashboardPage dashboardPage = verificationPage.validVerify(code);
        dashboardPage.checkDashboardVisible();
    }

    @Test
    void shouldBlockLoginAfterThreeInvalidPasswordAttempts() {
        DataHelper.UserData validUser = DataHelper.getValidUser();
        DataHelper.UserData invalidUser = DataHelper.getUserWithInvalidPassword();

        LoginPage loginPage = new LoginPage();

        loginPage.invalidLogin(invalidUser.getLogin(), invalidUser.getPassword() + "1");
        loginPage.invalidLogin(invalidUser.getLogin(), invalidUser.getPassword() + "2");
        loginPage.invalidLogin(invalidUser.getLogin(), invalidUser.getPassword() + "3");

        loginPage.validLogin(validUser.getLogin(), validUser.getPassword());

        loginPage.getErrorNotification().shouldHave(Condition.text("заблокирован"));
    }
}