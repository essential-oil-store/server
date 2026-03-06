package gateway.rest.controller.admin.product;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.product.upload.AdminUploadProductImageResponseDTO;
import util.ProductImageUploadUtil;

@WebServlet("/api/admin/products/upload-image")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 8L * 1024 * 1024,
    maxRequestSize = 10L * 1024 * 1024
)
public class AdminUploadProductImageController extends BaseController {
    private static final String IMAGE_PART_NAME = "image";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            Part imagePart = req.getPart(IMAGE_PART_NAME);
            String productIdRaw = req.getParameter("productId");
            String prefix = "admin_product";
            if (productIdRaw != null && !productIdRaw.trim().isEmpty()) {
                prefix = "admin_product_" + productIdRaw.trim();
            }

            String imagePath = ProductImageUploadUtil.saveImage(req, imagePart, prefix);
            AdminUploadProductImageResponseDTO responseDTO = new AdminUploadProductImageResponseDTO(imagePath);
            success(res, HttpServletResponse.SC_OK, "Admin product image uploaded successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
