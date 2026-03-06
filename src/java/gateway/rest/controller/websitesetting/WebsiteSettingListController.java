package gateway.rest.controller.websitesetting;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.websitesetting.WebsiteSettingListResponseDTO;
import service.websitesetting.list.WebsiteSettingListCommand;
import service.websitesetting.list.WebsiteSettingListResult;
import service.websitesetting.list.WebsiteSettingListService;

@WebServlet("/api/website-settings")
public class WebsiteSettingListController extends BaseController {

    @Inject
    private WebsiteSettingListService websiteSettingListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            // Get all settings
            WebsiteSettingListCommand command = new WebsiteSettingListCommand();
            WebsiteSettingListResult result = websiteSettingListService.execute(command);
            WebsiteSettingListResponseDTO responseDTO = new WebsiteSettingListResponseDTO(result.getSettings());
            success(res, HttpServletResponse.SC_OK, "Website settings retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
