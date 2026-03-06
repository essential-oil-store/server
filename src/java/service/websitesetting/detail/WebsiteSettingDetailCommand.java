package service.websitesetting.detail;

public class WebsiteSettingDetailCommand {
    private final Integer id;
    private final String name;

    public WebsiteSettingDetailCommand(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
