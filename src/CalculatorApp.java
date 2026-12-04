public class CalculatorApp {
    public static void main(String[] args) {
        CalculatorModel model = new CalculatorModel();
        CalculatorFrame view = new CalculatorFrame();
        CalculatorController controller = new CalculatorController(model, view);
        view.bindController(controller);
        view.setVisible(true);
    }
}
