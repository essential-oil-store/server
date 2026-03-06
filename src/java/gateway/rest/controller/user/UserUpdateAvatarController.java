package gateway.rest.controller.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.user.UserResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.user.updateavatar.UpdateUserAvatarCommand;
import service.user.updateavatar.UpdateUserAvatarResult;
import service.user.updateavatar.UpdateUserAvatarService;
import util.AvatarUploadUtil;

@WebServlet("/api/user/update-avatar")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, // 1MB
    maxFileSize = 5L * 1024 * 1024,  // 5MB
    maxRequestSize = 6L * 1024 * 1024
)
public class UserUpdateAvatarController extends BaseController {

    private static final String AVATAR_PART_NAME = "avatar";

    @Inject
    private UpdateUserAvatarService updateUserAvatarService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            if (user == null) {
                throw new exception.AuthenticationException("Authentication required");
            }

            Part avatarPart = req.getPart(AVATAR_PART_NAME);
            if (avatarPart == null || avatarPart.getSize() <= 0) {
                throw new exception.ValidationException("Avatar file is required (form-data key: avatar)");
            }

            String avatarUrl = AvatarUploadUtil.saveAvatar(req, avatarPart, "user_" + user.getId());
            UpdateUserAvatarCommand command = new UpdateUserAvatarCommand(user, avatarUrl);
            UpdateUserAvatarResult result = updateUserAvatarService.execute(command);
            UserResponseDTO responseDTO = new UserResponseDTO(result.getUser());
            success(res, HttpServletResponse.SC_OK, "User avatar updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }

}
