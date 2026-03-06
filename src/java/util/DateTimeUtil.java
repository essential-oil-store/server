package util;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class DateTimeUtil {
    private static final DateTimeFormatter APP_OFFSET_FORMATTER =
        DateTimeFormatter.ISO_OFFSET_DATE_TIME.withZone(AppTimeUtil.getZoneId());

    private DateTimeUtil() {
        //
    }

    public static String formatAppOffsetDateTime(Instant instant) {
        if (instant == null) {
            return null;
        }
        return APP_OFFSET_FORMATTER.format(instant);
    }
}
