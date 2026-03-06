package gateway.rest.controller.websitesetting;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.websitesetting.WebsiteSettingResponseDTO;
import gateway.rest.dto.websitesetting.create.CreateWebsiteSettingRequestDTO;
import service.websitesetting.create.CreateWebsiteSettingCommand;
import service.websitesetting.create.CreateWebsiteSettingResult;
import service.websitesetting.create.CreateWebsiteSettingService;

@WebServlet("/api/admin/website-settings/create")
public class WebsiteSettingCreateController extends BaseController {

    @Inject
    private CreateWebsiteSettingService createWebsiteSettingService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            CreateWebsiteSettingRequestDTO requestDTO = input(req, CreateWebsiteSettingRequestDTO.class);
            CreateWebsiteSettingCommand command = new CreateWebsiteSettingCommand(requestDTO.name, requestDTO.value);
            CreateWebsiteSettingResult result = createWebsiteSettingService.execute(command);

            // Convert result to response DTO
            WebsiteSettingResponseDTO responseDTO = new WebsiteSettingResponseDTO(result.getSetting());
            success(res, HttpServletResponse.SC_CREATED, "Admin website setting created successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
