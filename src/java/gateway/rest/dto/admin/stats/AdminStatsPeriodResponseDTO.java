package gateway.rest.dto.admin.stats;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AdminStatsPeriodResponseDTO {
    public String selectedPeriod;
    public AdminStatsTotalResponseDTO total;
    public AdminStatsPeriodDetailResponseDTO period;

    public AdminStatsPeriodResponseDTO() {
        //
    }

    public AdminStatsPeriodResponseDTO(
        String selectedPeriod,
        AdminStatsTotalResponseDTO total,
        AdminStatsPeriodDetailResponseDTO period
    ) {
        this.selectedPeriod = selectedPeriod;
        this.total = total;
        this.period = period;
    }
}
