package ru.netology.data;

import lombok.Value;

public class DataHelper {

    private DataHelper() {
    }

    public static UserData getValidUser() {
        return new UserData("vasya", "qwerty123");
    }

    public static String generateInvalidPassword() {
        return "wrong" + System.currentTimeMillis();
    }

    @Value
    public static class UserData {
        String login;
        String password;
    }
}