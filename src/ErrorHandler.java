public class ErrorHandler {
    public void handle(Exception e) {
        System.err.println(e.getMessage());
        e.printStackTrace();
    }
}
