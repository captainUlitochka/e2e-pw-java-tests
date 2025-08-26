package config;

import lombok.extern.slf4j.Slf4j;
import org.aeonbits.owner.ConfigCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import slf4jansi.AnsiLogger;

@Slf4j
public class ConfigurationManager {
    private static final Logger logger = AnsiLogger.of(LoggerFactory.getLogger(ConfigurationManager.class));

    public static Configuration config() {
        return ConfigCache.get(Configuration.class);
    }
}
