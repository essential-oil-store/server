package gateway.rest.dto.websitesetting;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import model.WebsiteSetting;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WebsiteSettingResponseDTO {
    public int id;
    public String name;
    public String value;

    public WebsiteSettingResponseDTO() {
        //
    }

    public WebsiteSettingResponseDTO(WebsiteSetting setting) {
        this.id = setting.getId();
        this.name = setting.getName();
        this.value = setting.getValue();
    }
}
