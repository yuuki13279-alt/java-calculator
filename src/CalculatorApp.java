import javax.swing.SwingUtilities;

public class CalculatorApp {

    /**
     * 電卓アプリケーションのエントリーポイント
     * @param args  コマンドライン引数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            CalculatorModel model = new CalculatorModel();
            CalculatorFrame view = new CalculatorFrame();
            CalculatorController controller = new CalculatorController(model, view);
            view.bindController(controller);
            view.setVisible(true);

    });
    }
}
