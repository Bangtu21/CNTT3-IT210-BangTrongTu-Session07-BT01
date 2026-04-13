package data_binding.session07_bt01.model.entity;

import org.springframework.web.bind.annotation.PostMapping;

public class RestaurentProfile {
    private String name;
    private String phone;
    private boolean actvie;

    public RestaurentProfile(String name, String phone, boolean actvie) {
        this.name = name;
        this.phone = phone;
        this.actvie = actvie;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isActvie() {
        return actvie;
    }

    public void setActvie(boolean actvie) {
        this.actvie = actvie;
    }
}
