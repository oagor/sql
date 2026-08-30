package ru.netology.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class DashboardPage {

    private final SelenideElement heading = $(".heading");

    public void checkDashboardVisible() {
        heading.shouldHave(com.codeborne.selenide.Condition.text("Личный кабинет"));
    }
}