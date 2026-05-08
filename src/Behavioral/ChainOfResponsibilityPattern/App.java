package Behavioral.ChainOfResponsibilityPattern;

public class App {
    public static void main(String[] args) {
        Handler authN = new AuthenticationFilter();
        Handler authZ = new AuthorizationFilter();
        authN.setNext(authZ);

        Request request = new Request("BAKA", "ADMIN");
        authN.handle(request);

        Request fake = new Request("DUMMY", "USER");
        authN.handle(fake);
    }
}
