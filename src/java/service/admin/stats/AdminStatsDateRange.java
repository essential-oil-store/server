package service.admin.stats;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

import util.AppTimeUtil;

public class AdminStatsDateRange {
    private final Instant startDate;
    private final Instant endDate;

    public AdminStatsDateRange(Instant startDate, Instant endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Instant getStartDate() {
        return startDate;
    }

    public Instant getEndDate() {
        return endDate;
    }

    public static AdminStatsDateRange fromPeriod(AdminStatsPeriod period) {
        ZoneId zoneId = AppTimeUtil.getZoneId();
        LocalDate now = LocalDate.now(zoneId);
        Instant endDate = AppTimeUtil.now();
        Instant startDate;

        switch (period) {
            case DAY:
                startDate = now.atStartOfDay(zoneId).toInstant();
                break;
            case WEEK:
                startDate = now.minusDays(7).atStartOfDay(zoneId).toInstant();
                break;
            case MONTH:
                startDate = now.minusMonths(1).atStartOfDay(zoneId).toInstant();
                break;
            case YEAR:
                startDate = now.minusYears(1).atStartOfDay(zoneId).toInstant();
                break;
            case ALL:
            default:
                startDate = Instant.ofEpochMilli(0);
                break;
        }

        return new AdminStatsDateRange(startDate, endDate);
    }
}
