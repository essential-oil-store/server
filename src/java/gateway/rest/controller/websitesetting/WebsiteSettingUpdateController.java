package gateway.rest.controller.websitesetting;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.websitesetting.WebsiteSettingResponseDTO;
import gateway.rest.dto.websitesetting.update.UpdateWebsiteSettingRequestDTO;
import service.websitesetting.update.UpdateWebsiteSettingCommand;
import service.websitesetting.update.UpdateWebsiteSettingResult;
import service.websitesetting.update.UpdateWebsiteSettingService;

@WebServlet("/api/admin/website-settings/update")
public class WebsiteSettingUpdateController extends BaseController {

    @Inject
    private UpdateWebsiteSettingService updateWebsiteSettingService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            UpdateWebsiteSettingRequestDTO requestDTO = input(req, UpdateWebsiteSettingRequestDTO.class);

            UpdateWebsiteSettingCommand command = new UpdateWebsiteSettingCommand(requestDTO.name, requestDTO.value);
            UpdateWebsiteSettingResult result = updateWebsiteSettingService.execute(command);

            // Convert result to response DTO
            WebsiteSettingResponseDTO responseDTO = new WebsiteSettingResponseDTO(result.getSetting());
            success(res, HttpServletResponse.SC_OK, "Admin website setting updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
