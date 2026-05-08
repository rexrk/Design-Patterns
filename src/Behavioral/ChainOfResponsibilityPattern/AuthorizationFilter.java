package Behavioral.ChainOfResponsibilityPattern;

public class AuthorizationFilter extends Handler{
    @Override
    public void handle(Request request){
        if (!request.role().equalsIgnoreCase("ADMIN")) {
            System.out.println("Authorization failed for " + request.role());
            return;
        }

        System.out.println("Authorization success for " + request.role());

        if(this.next != null) {
            this.next.handle(request);
        }
    }
}
