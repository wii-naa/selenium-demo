package id.anteraja.selenium.properties;

public class ApplicationConfig {
    private final String userName;
    private final String password;
    private final String invalidUser;
    private final String invalidPassword;
    private final String timeout;


    public ApplicationConfig(String userName, String password, String invalidUser, String invalidPassword, String timeout) {
        this.userName = userName;
        this.password = password;
        this.invalidUser = invalidUser;
        this.invalidPassword = invalidPassword;
        this.timeout = timeout;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getInvalidUser() {
        return invalidUser;
    }

    public String getInvalidPassword() {
        return invalidPassword;
    }

    public String getTimeout() {
        return timeout;
    }


    @Override
    public String toString(){
        return "ApplicationConfig{" +
                ", userName='" +userName+'\''+
                ", password='" +password+'\''+
                ", invalidUser='" +invalidUser+'\''+
                ", invalidPassword='"+invalidPassword+'\''+
                ", timeout='"+timeout+'\''+'}';

    }

}
