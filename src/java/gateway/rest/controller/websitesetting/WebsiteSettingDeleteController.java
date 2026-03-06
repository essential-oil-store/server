package gateway.rest.controller.websitesetting;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.websitesetting.detail.WebsiteSettingDetailRequestDTO;
import service.websitesetting.delete.DeleteWebsiteSettingCommand;
import service.websitesetting.delete.DeleteWebsiteSettingService;

@WebServlet("/api/admin/website-settings/delete")
public class WebsiteSettingDeleteController extends BaseController {

    @Inject
    private DeleteWebsiteSettingService deleteWebsiteSettingService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            WebsiteSettingDetailRequestDTO requestDTO = query(req, WebsiteSettingDetailRequestDTO.class);
            DeleteWebsiteSettingCommand command = new DeleteWebsiteSettingCommand(requestDTO.id, requestDTO.name);
            deleteWebsiteSettingService.execute(command);

            success(res, HttpServletResponse.SC_OK, "Admin website setting deleted successfully", null);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
