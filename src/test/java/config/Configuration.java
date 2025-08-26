package config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:allure.properties",
        "classpath:${environment}/config.properties"
})
public interface Configuration extends Config {

    @Key("base.url")
    String baseUrl();

    @Key("base.host")
    String baseHost();

    @Key("base.domain")
    String baseDomain();

    @Key("base.test.video.path")
    String baseTestVideoPath();

    @Key("properties.path")
    String propertiesPath();

    // Авторизация
    @Key("session.path")
    String sessionPath();

    @Key("use.saved.session")
    boolean useSavedSession();

    // PlayWright
    String browser();

    boolean headless();

    @Key("slow.motion")
    int slowMotion();

    int timeout();

    boolean video();

    @Key("custom.data.attribute")
    String customDataAttribute();

    // Отчеты
    @Key("allure.results.directory")
    String allureResultsDir();
}
