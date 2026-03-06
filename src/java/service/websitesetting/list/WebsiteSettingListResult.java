package service.websitesetting.list;

import java.util.List;

import model.WebsiteSetting;

public class WebsiteSettingListResult {
    private final List<WebsiteSetting> settings;

    public WebsiteSettingListResult(List<WebsiteSetting> settings) {
        this.settings = settings;
    }

    public List<WebsiteSetting> getSettings() {
        return settings;
    }
}
