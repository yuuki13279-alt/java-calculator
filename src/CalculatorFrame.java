import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * 電卓のGUIを担当するクラス
 * レイアウトやボタンなどの、ディスプレイ表示の構築を担う。
 */

public class CalculatorFrame extends JFrame {
    private JLabel displayJLabel;
    private JPanel keypadpanel;
    private CalculatorController controller;
    private JButton[] didiButtons = new JButton[17];


    /** 電卓フレームの初期化 */
    public CalculatorFrame() {

        setTitle("Calculator"); 

        /** ウィンドウのサイズ */
        setSize(300, 400); 

        /**
         * ウィンドウの閉じるボタンをクリックした時の動作設定
         * EXIT_ON_CLOSE を設定すると、ウィンドウを閉じるとプログラムが終了
        */
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        /** 0を表示（右寄せ） */
        displayJLabel = new JLabel("0", JLabel.RIGHT);

        /** フォントの設定 */
        displayJLabel.setFont(new Font("Monospaced", Font.PLAIN, 32));

        /** ディスプレイを上部に配置 */
        add(displayJLabel, BorderLayout.NORTH);

        /** パネルの作成 */
        keypadpanel = new JPanel();

        /** パネル内の配置 */
        keypadpanel.setLayout(new GridLayout(5, 4, 4, 4)); /** 行, 列, 水平間隔, 垂直間隔 */

        /** 画面中央にパネルを配置 */
        add(keypadpanel, BorderLayout.CENTER);

    }

    public void setDisplay(String text) {
        displayJLabel.setText(text);
    }
    

    /**
     * ボタンと処理を繋ぐメソッド
     */
    public void bindController(CalculatorController c) {
        this.controller = c;
        
        /** ボタンに表示する文字と、並びを決める配列 */
        String[] buttonLabels = {
            "7", "8", "9", "÷",
            "4", "5", "6", "×",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C"
        };

        /** パネルにボタンを配置 */
        for(int i = 0; i < didiButtons.length; i++) {
            didiButtons[i] = new JButton(buttonLabels[i]);
            keypadpanel.add(didiButtons[i]);

            /** ボタンが押されたときの処理の設定 */
            didiButtons[i].addActionListener(e -> {
                String clickedButton = e.getActionCommand();

                switch (clickedButton) {
                    case "+":
                        controller.onOperator(Operator.ADD);
                        break;

                    case "-":
                        controller.onOperator(Operator.SUB);
                        break;

                    case "×":
                        controller.onOperator(Operator.MUL);
                        break;

                    case "÷":
                        controller.onOperator(Operator.DIV);
                        break;

                    case "=":
                        controller.onEquals();
                        break;

                    case "C":
                        controller.onClear();
                        break;

                    case ".":
                        controller.onDot();
                        break;

                    default:
                        controller.onDigit(clickedButton.charAt(0));
                        break;
                }
            });
        }
    }
}
