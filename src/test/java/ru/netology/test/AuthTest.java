package ru.netology.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.data.SQLHelper;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;
import ru.netology.page.VerificationPage;

public class AuthTest {

    @AfterAll
    static void cleanUp() {
        SQLHelper.cleanDatabase();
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

        LoginPage loginPage = new LoginPage();

        loginPage.invalidLogin(validUser.getLogin(), DataHelper.generateInvalidPassword());
        loginPage.invalidLogin(validUser.getLogin(), DataHelper.generateInvalidPassword());
        loginPage.invalidLogin(validUser.getLogin(), DataHelper.generateInvalidPassword());

        loginPage.validLogin(validUser.getLogin(), validUser.getPassword());

        loginPage.checkBlockedErrorVisible();
    }
}