package service.websitesetting.create;

public class CreateWebsiteSettingCommand {
    private final String name;
    private final String value;

    public CreateWebsiteSettingCommand(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
