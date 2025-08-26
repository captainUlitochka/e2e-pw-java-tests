package utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;

import java.nio.file.Paths;

import static config.ConfigurationManager.config;

public class SessionManager {
    private static final String SESSION_FILE_NAME_PART = "-sessionstate.json";

    public static void saveContext(BrowserContext context, String login) {
        context.storageState(new BrowserContext.StorageStateOptions().setPath(Paths.get(
                config().sessionPath() + login + SESSION_FILE_NAME_PART)));
    }

    public static BrowserContext getContextByLogin(Browser browser, String login) {
        return browser.newContext(
                new Browser.NewContextOptions().setStorageStatePath(Paths.get(config().sessionPath() + login + SESSION_FILE_NAME_PART)));
    }

}
