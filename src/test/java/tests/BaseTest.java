package tests;

import com.google.common.collect.ImmutableMap;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.opentest4j.AssertionFailedError;
//import pages.CIAM.LoginPage;
//import pages.MainPage;
//import selfservicee2etests.api.ApiHelper;
import enums.UserLogins;
import models.UserInfo;
import utils.BrowserManager;
import utils.SessionManager;
import utils.UsersManager;
//import utils.BasePageFactory;

import static config.ConfigurationManager.config;

@Slf4j
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {

    public static String tokenForAPI;

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    public String authToken = "";

    @BeforeAll
    public void initBrowser() {
        playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute(config().customDataAttribute());
        browser = BrowserManager.getBrowser(playwright);
        if (!config().useSavedSession())
            saveSessions();

        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("Platform", System.getProperty("os.name"))
                        .put("Version", System.getProperty("os.version"))
                        .put("Browser", config().browser().toUpperCase())
                        .put("Context URL", config().baseUrl())
                        .build(),
                config().allureResultsDir() + "/");
    }

    @AfterEach
    public void closeContext() {
        context.close();
    }

    @AfterAll
    public void close() {
        browser.close();
        playwright.close();
    }

    protected Boolean isAlreadyLoggedIn() {
        return page.context().cookies().stream()
                .anyMatch(c -> c.name.equals("KEYCLOAK_IDENTITY"));
    }

    private LoginPage openLoginPage() {
        page.navigate(config().baseUrl());
        page.waitForLoadState(LoadState.LOAD);
        return BasePageFactory.createInstance(page, LoginPage.class);
    }

    protected MainPage openMainPage(UserLogins roleKey) {
        context = SessionManager.getContextByLogin(browser, UsersManager.getLogin(roleKey));
        context.setDefaultTimeout(config().timeout());
        page = context.newPage();
        page.navigate(config().baseUrl());
        page.waitForLoadState(LoadState.LOAD);

        return BasePageFactory.createInstance(page, MainPage.class);
    }

    private void saveSessions() {
        for (UserInfo uInfo : UsersManager.accounts.values()) {
            context = browser.newContext();
            page = context.newPage();

            if (!isAlreadyLoggedIn()) {
                try {
                    openLoginPage().login(uInfo.getLogin(), uInfo.getPassword());
                } catch (Exception | AssertionFailedError e) {
                    throw new RuntimeException(
                            "Неудачная авторизация под аккаунтом: " + uInfo.getLogin(), e);
                }
            }

            SessionManager.saveContext(context, uInfo.getLogin());
            context.close();
        }
    }
}