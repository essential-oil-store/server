package service.websitesetting.detail;

import model.WebsiteSetting;

public class WebsiteSettingDetailResult {
    private final WebsiteSetting setting;

    public WebsiteSettingDetailResult(WebsiteSetting setting) {
        this.setting = setting;
    }

    public WebsiteSetting getSetting() {
        return setting;
    }
}
