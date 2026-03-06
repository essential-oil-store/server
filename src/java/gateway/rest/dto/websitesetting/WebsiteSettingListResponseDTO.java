package gateway.rest.dto.websitesetting;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import model.WebsiteSetting;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WebsiteSettingListResponseDTO {
    public List<WebsiteSettingResponseDTO> settings;

    public WebsiteSettingListResponseDTO() {
        //
    }

    public WebsiteSettingListResponseDTO(List<WebsiteSetting> settings) {
        this.settings = new ArrayList<>();
        for (WebsiteSetting setting : settings) {
            this.settings.add(new WebsiteSettingResponseDTO(setting));
        }
    }
}
