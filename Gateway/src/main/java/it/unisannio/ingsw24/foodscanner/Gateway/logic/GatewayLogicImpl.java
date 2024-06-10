package it.unisannio.ingsw24.foodscanner.Gateway.logic;

public class GatewayLogicImpl implements GatewayLogic{
    private final String loginAddress;
    private final String registrationAddress;
    public GatewayLogicImpl() {
        String loginHost = System.getenv("LOGIN_HOST");
        String loginPort = System.getenv("LOGIN_PORT");
        if (loginHost == null) {
            loginHost = "localhost";
        }
        if (loginPort == null) {
            loginPort = "8083";
        }
        loginAddress = "http://" + loginHost + ":" + loginPort + "/rest/login";
        String registrationHost = System.getenv("REGISTRATION_HOST");
        String registrationPort = System.getenv("REGISTRATION_PORT");
        if (registrationHost == null) {
            registrationHost = "localhost";
        }
        if (registrationPort == null) {
            registrationPort = "8082";
        }
        registrationAddress = "http://" + registrationHost + ":" + registrationPort + "/rest/registration";


    }
}
