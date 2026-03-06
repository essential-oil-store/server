package gateway.rest.controller.admin.category;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.category.upload.AdminUploadCategoryImageResponseDTO;
import util.CategoryImageUploadUtil;

@WebServlet("/api/admin/categories/upload-image")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 8L * 1024 * 1024,
    maxRequestSize = 10L * 1024 * 1024
)
public class AdminUploadCategoryImageController extends BaseController {
    private static final String IMAGE_PART_NAME = "image";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            Part imagePart = req.getPart(IMAGE_PART_NAME);
            String prefix = "admin_category";

            String imagePath = CategoryImageUploadUtil.saveImage(req, imagePart, prefix);
            AdminUploadCategoryImageResponseDTO responseDTO = new AdminUploadCategoryImageResponseDTO(imagePath);
            success(res, HttpServletResponse.SC_OK, "Admin category image uploaded successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
