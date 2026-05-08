package Behavioral.ChainOfResponsibilityPattern;

public class AuthenticationFilter extends Handler{

    @Override
    public void handle(Request request) {
        if (!request.user().equalsIgnoreCase("BAKA")) {
            System.out.println("Authentication failed for " + request.user());
            return;
        }

        System.out.println("Authentication success for " + request.user());

        if (next != null) {
            next.handle(request);
        }
    }
}
