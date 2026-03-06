package service.websitesetting.update;

import exception.ValidationException;

public class UpdateWebsiteSettingCommand {
    private final String name;
    private final String value;

    public UpdateWebsiteSettingCommand(String name, String value) {
        String normalizedName = name != null ? name.trim() : null;
        String normalizedValue = value != null ? value.trim() : null;

        if (normalizedName == null || normalizedName.isEmpty()) {
            throw new ValidationException("name is required");
        }
        if (normalizedValue == null || normalizedValue.isEmpty()) {
            throw new ValidationException("value is required");
        }

        this.name = normalizedName;
        this.value = normalizedValue;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
