package service.websitesetting.update;

import model.WebsiteSetting;

public class UpdateWebsiteSettingResult {
    private final WebsiteSetting setting;

    public UpdateWebsiteSettingResult(WebsiteSetting setting) {
        this.setting = setting;
    }

    public WebsiteSetting getSetting() {
        return setting;
    }
}
