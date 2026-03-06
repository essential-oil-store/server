package service.admin.stats;

public enum AdminStatsPeriod {
    DAY("day"),
    WEEK("week"),
    MONTH("month"),
    YEAR("year"),
    ALL("all");

    private final String value;

    AdminStatsPeriod(String value) {
        this.value = value;
    }

    public static AdminStatsPeriod fromValue(String value) {
        if (value == null) {
            return null;
        }

        for (AdminStatsPeriod period : values()) {
            if (period.value.equalsIgnoreCase(value)) {
                return period;
            }
        }

        return null;
    }
}
