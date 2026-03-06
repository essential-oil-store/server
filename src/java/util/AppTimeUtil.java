package util;

import java.time.Instant;
import java.time.ZoneId;
import java.util.TimeZone;

public class AppTimeUtil {
    private static final String PROPERTIES_FILE = "app/app";
    private static final String APP_TIMEZONE_KEY = "app.timezone";
    private static final String DEFAULT_US_TIMEZONE = "America/New_York";

    private static ZoneId zoneId;

    private AppTimeUtil() {
        //
    }

    public static synchronized ZoneId getZoneId() {
        if (zoneId != null) {
            return zoneId;
        }

        String timezone = DEFAULT_US_TIMEZONE;
        try {
            timezone = PropertiesUtil.getProperty(PROPERTIES_FILE, APP_TIMEZONE_KEY, DEFAULT_US_TIMEZONE);
        } catch (Exception e) {
            timezone = DEFAULT_US_TIMEZONE;
        }

        try {
            zoneId = ZoneId.of(timezone);
        } catch (Exception e) {
            zoneId = ZoneId.of(DEFAULT_US_TIMEZONE);
        }

        return zoneId;
    }

    public static TimeZone getTimeZone() {
        return TimeZone.getTimeZone(getZoneId());
    }

    public static Instant now() {
        return Instant.now();
    }
}
