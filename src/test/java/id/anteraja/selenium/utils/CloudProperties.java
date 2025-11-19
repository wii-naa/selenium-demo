package id.anteraja.selenium.utils;

import id.anteraja.selenium.properties.ApplicationConfig;
import id.anteraja.selenium.properties.JsonParser;

public class CloudProperties {

    private final ApplicationConfig applicationConfig;

    public CloudProperties(JsonParser parser) {
        this.applicationConfig = parser.getApplicationConfig();
    }

    public String validUser(){
        return applicationConfig.getUserName();
    }

    public String validPass(){
        return applicationConfig.getPassword();
    }

    public String invalidUser(){
        return applicationConfig.getInvalidUser();
    }

    public String invalidPass(){
        return applicationConfig.getInvalidPassword();
    }

    public String getTimeout(){
        return applicationConfig.getTimeout();
    }
}
