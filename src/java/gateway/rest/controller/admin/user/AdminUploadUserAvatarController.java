package gateway.rest.controller.admin.user;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.user.upload.AdminUploadUserAvatarResponseDTO;
import util.AvatarUploadUtil;

@WebServlet("/api/admin/users/upload-avatar")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 5L * 1024 * 1024,
    maxRequestSize = 6L * 1024 * 1024
)
public class AdminUploadUserAvatarController extends BaseController {
    private static final String AVATAR_PART_NAME = "avatar";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            Part avatarPart = req.getPart(AVATAR_PART_NAME);
            String userIdRaw = req.getParameter("userId");
            String prefix = "admin_user";
            if (userIdRaw != null && !userIdRaw.trim().isEmpty()) {
                prefix = "admin_user_" + userIdRaw.trim();
            }

            String avatarPath = AvatarUploadUtil.saveAvatar(req, avatarPart, prefix);
            AdminUploadUserAvatarResponseDTO responseDTO = new AdminUploadUserAvatarResponseDTO(avatarPath);
            success(res, HttpServletResponse.SC_OK, "Admin user avatar uploaded successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
