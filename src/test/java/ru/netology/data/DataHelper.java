package ru.netology.data;

public class DataHelper {

    private DataHelper() {
    }

    public static UserData getValidUser() {
        return new UserData("vasya", "qwerty123");
    }

    public static UserData getUserWithInvalidPassword() {
        return new UserData("vasya", "wrongpass");
    }

    public static class UserData {
        private final String login;
        private final String password;

        public UserData(String login, String password) {
            this.login = login;
            this.password = password;
        }

        public String getLogin() {
            return login;
        }

        public String getPassword() {
            return password;
        }
    }
}