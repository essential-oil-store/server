package util;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

import exception.BusinessException;
import exception.ValidationException;

public final class CategoryImageUploadUtil {
    private CategoryImageUploadUtil() {
        //
    }

    public static String saveImage(HttpServletRequest req, Part imagePart, String filenamePrefix)
        throws IOException, ValidationException, BusinessException {
        if (imagePart == null || imagePart.getSize() <= 0) {
            throw new ValidationException("Image file is required (form-data key: image)");
        }

        String contentType = imagePart.getContentType();
        if (contentType == null || !contentType.toLowerCase().startsWith("image/")) {
            throw new ValidationException("Image must be an image file");
        }

        String uploadDirRealPath = req.getServletContext().getRealPath("/uploads/categories");
        if (uploadDirRealPath == null || uploadDirRealPath.trim().isEmpty()) {
            throw new BusinessException("Upload directory is not configured");
        }

        Path uploadDir = Paths.get(uploadDirRealPath);
        Files.createDirectories(uploadDir);

        String submitted = getSubmittedFileName(imagePart);
        String ext = getSafeExtension(submitted, contentType);

        String filename = filenamePrefix + "_" + Instant.now().toEpochMilli() + ext;
        Path targetPath = uploadDir.resolve(filename).normalize();

        try (InputStream in = imagePart.getInputStream();
             FileOutputStream out = new FileOutputStream(targetPath.toFile())) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        }

        return "/uploads/categories/" + filename;
    }

    private static String getSubmittedFileName(Part part) {
        try {
            String header = part.getHeader("content-disposition");
            if (header == null) {
                return null;
            }
            for (String cd : header.split(";")) {
                String trimmed = cd.trim();
                if (trimmed.startsWith("filename=")) {
                    String name = trimmed.substring("filename=".length()).trim().replace("\"", "");
                    int lastSlash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
                    if (lastSlash >= 0) {
                        name = name.substring(lastSlash + 1);
                    }
                    return name;
                }
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private static String getSafeExtension(String submittedFileName, String contentType) {
        String ext = "";
        if (submittedFileName != null) {
            int dot = submittedFileName.lastIndexOf('.');
            if (dot >= 0 && dot < submittedFileName.length() - 1) {
                ext = submittedFileName.substring(dot).toLowerCase();
            }
        }

        if (ext.equals(".png") || ext.equals(".jpg") || ext.equals(".jpeg") || ext.equals(".webp") || ext.equals(".gif")) {
            return ext;
        }

        if ("image/png".equalsIgnoreCase(contentType)) return ".png";
        if ("image/jpeg".equalsIgnoreCase(contentType)) return ".jpg";
        if ("image/webp".equalsIgnoreCase(contentType)) return ".webp";
        if ("image/gif".equalsIgnoreCase(contentType)) return ".gif";

        return ".png";
    }
}
