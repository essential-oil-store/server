package gateway.rest.controller.admin;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.stats.AdminStatsResponseMapper;
import gateway.rest.dto.admin.stats.AdminStatsPeriodResponseDTO;
import gateway.rest.dto.admin.stats.AdminStatsRequestDTO;
import service.admin.stats.AdminStatsPeriod;
import service.admin.stats.AdminStatsPeriodResult;
import service.admin.stats.GetAdminStatsByPeriodCommand;
import service.admin.stats.GetAdminStatsByPeriodService;
import exception.ValidationException;

@WebServlet("/api/admin/stats")
public class AdminStatsController extends BaseController {

    @Inject
    private GetAdminStatsByPeriodService getAdminStatsByPeriodService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminStatsRequestDTO requestDTO = query(req, AdminStatsRequestDTO.class);
            
            // Default to "all" if period not provided
            String periodInput = (requestDTO.period != null && !requestDTO.period.trim().isEmpty())
                ? requestDTO.period.trim().toLowerCase() 
                : "all";

            AdminStatsPeriod period = AdminStatsPeriod.fromValue(periodInput);
            if (period == null) {
                error(res, HttpServletResponse.SC_BAD_REQUEST, "Invalid period. Must be: day, week, month, year, or all");
                return;
            }

            AdminStatsPeriodResult result = getAdminStatsByPeriodService.execute(new GetAdminStatsByPeriodCommand(period));
            AdminStatsPeriodResponseDTO responseDTO = AdminStatsResponseMapper.toPeriodResponse(result, period);
            success(res, HttpServletResponse.SC_OK, "Admin stats retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
