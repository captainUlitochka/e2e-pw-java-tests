package utils;

import enums.UserLogins;
import models.UserInfo;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static config.ConfigurationManager.config;

public class UsersManager {

    private static final String USERS_LIST = config() + "/users-list.properties";
    public static Map<String, UserInfo> accounts = readUserLoginsFromFile(USERS_LIST);

    private static Map<String, UserInfo> readUserLoginsFromFile(String environmentPropertiesFileName) {
        Map<String, UserInfo> logins = new HashMap<>();
        Properties properties = new Properties();

        try (InputStream input = new FileInputStream(config().propertiesPath() + environmentPropertiesFileName)) {
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            for (String userRoleKey : properties.stringPropertyNames()) {
                String value = properties.getProperty(userRoleKey);
                String login = value.split(",")[0];
                String password = value.split(",")[1];

                logins.put(userRoleKey, new UserInfo(login, password));
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
        }

        return logins;
    }

    public static String getLogin(String userRoleKey) {
        return accounts.get(userRoleKey).getLogin();
    }

    public static String getLogin(UserLogins loginEnum) {
        return accounts.get(loginEnum.getName()).getLogin();
    }

    public static String getPassword(UserLogins loginEnum) {
        return accounts.get(loginEnum.getName()).getPassword();
    }
}
