package service.admin.stats;

public class GetAdminStatsByPeriodCommand {
    private final AdminStatsPeriod period;

    public GetAdminStatsByPeriodCommand(AdminStatsPeriod period) {
        this.period = period;
    }

    public AdminStatsPeriod getPeriod() {
        return period;
    }
}
