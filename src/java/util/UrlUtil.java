package util;

public class UrlUtil {
    private static final String PROPERTIES_FILE = "app/app";
    private static final String APP_URL_KEY = "app.url";
    
    private static String appUrl = null;

    /**
     * Get the base application URL from configuration
     * @return Application base URL (e.g., "http://localhost:8080/EssentialOilStore")
     */
    private static String getAppUrl() {
        if (appUrl == null) {
            appUrl = PropertiesUtil.getProperty(PROPERTIES_FILE, APP_URL_KEY, "http://localhost:8080/EssentialOilStore");
            // Remove trailing slash if exists
            if (appUrl.endsWith("/")) {
                appUrl = appUrl.substring(0, appUrl.length() - 1);
            }
        }
        return appUrl;
    }

    /**
     * Build full URL for an asset path
     * @param path Asset path (e.g., "/uploads/avatars/user_2_1770875975600.jpg")
     * @return Full URL (e.g., "http://localhost:8080/EssentialOilStore/uploads/avatars/user_2_1770875975600.jpg")
     */
    public static String getAssetUrl(String path) {
        if (path == null || path.trim().isEmpty()) {
            return "";
        }
        
        String normalizedPath = path.trim();
        
        // If path already starts with http:// or https://, return as is
        if (normalizedPath.startsWith("http://") || normalizedPath.startsWith("https://")) {
            return normalizedPath;
        }
        
        // Ensure path starts with /
        if (!normalizedPath.startsWith("/")) {
            normalizedPath = "/" + normalizedPath;
        }
        
        // Build full URL
        return getAppUrl() + normalizedPath;
    }
}
