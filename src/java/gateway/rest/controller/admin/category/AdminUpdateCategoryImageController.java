package gateway.rest.controller.admin.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import exception.BusinessException;
import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.category.updateimage.AdminUpdateCategoryImageResponseDTO;
import service.admin.category.updateimage.AdminUpdateCategoryImageCommand;
import service.admin.category.updateimage.AdminUpdateCategoryImageResult;
import service.admin.category.updateimage.AdminUpdateCategoryImageService;
import util.CategoryImageUploadUtil;

@WebServlet("/api/admin/categories/update-image")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 8L * 1024 * 1024,
    maxRequestSize = 10L * 1024 * 1024
)
public class AdminUpdateCategoryImageController extends BaseController {
    private static final String IMAGE_PART_NAME = "image";

    @Inject
    private AdminUpdateCategoryImageService adminUpdateCategoryImageService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            Part imagePart = req.getPart(IMAGE_PART_NAME);
            String categoryIdRaw = req.getParameter("categoryId");
            Integer categoryId = null;
            if (categoryIdRaw != null && !categoryIdRaw.trim().isEmpty()) {
                try {
                    categoryId = Integer.valueOf(categoryIdRaw.trim());
                } catch (NumberFormatException e) {
                    throw new ValidationException("categoryId must be a number");
                }
            }

            String prefix = "admin_category";
            if (categoryId != null) {
                prefix = "admin_category_" + categoryId;
            }
            String imagePath = CategoryImageUploadUtil.saveImage(req, imagePart, prefix);

            AdminUpdateCategoryImageCommand command = new AdminUpdateCategoryImageCommand(categoryId, imagePath);
            AdminUpdateCategoryImageResult result = adminUpdateCategoryImageService.execute(command);
            AdminUpdateCategoryImageResponseDTO responseDTO = new AdminUpdateCategoryImageResponseDTO(result.getCategory().getImage());
            success(res, HttpServletResponse.SC_OK, "Admin category image updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
