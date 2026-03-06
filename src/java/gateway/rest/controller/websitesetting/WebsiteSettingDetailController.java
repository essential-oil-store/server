package gateway.rest.controller.websitesetting;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.websitesetting.WebsiteSettingResponseDTO;
import gateway.rest.dto.websitesetting.detail.WebsiteSettingDetailRequestDTO;
import service.websitesetting.detail.WebsiteSettingDetailCommand;
import service.websitesetting.detail.WebsiteSettingDetailResult;
import service.websitesetting.detail.WebsiteSettingDetailService;

@WebServlet("/api/website-settings/detail")
public class WebsiteSettingDetailController extends BaseController {

    @Inject
    private WebsiteSettingDetailService websiteSettingDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            WebsiteSettingDetailRequestDTO requestDTO = query(req, WebsiteSettingDetailRequestDTO.class);
            WebsiteSettingDetailCommand command = new WebsiteSettingDetailCommand(requestDTO.id, requestDTO.name);
            WebsiteSettingDetailResult result = websiteSettingDetailService.execute(command);

            // Convert result to response DTO
            WebsiteSettingResponseDTO responseDTO = new WebsiteSettingResponseDTO(result.getSetting());
            success(res, HttpServletResponse.SC_OK, "Website setting retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
