package service.websitesetting.create;

import model.WebsiteSetting;

public class CreateWebsiteSettingResult {
    private final WebsiteSetting setting;

    public CreateWebsiteSettingResult(WebsiteSetting setting) {
        this.setting = setting;
    }

    public WebsiteSetting getSetting() {
        return setting;
    }
}
