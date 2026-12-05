import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;

/**
 * 電卓のGUIを担当するクラス
 * レイアウトやボタンなどの、ディスプレイ表示の構築を担う。
 */

public class CalculatorFrame extends JFrame {
    private JLabel displayJLabel;
    private JPanel keypadpanel;
    private CalculatorController controller;
    private JButton[] didiButtons = new JButton[17];


    /** コンストラクタ 
     * 電卓のGUIを構築する
    */
    public CalculatorFrame() {

        // ウィンドウのタイトルを設定
        setTitle("Calculator"); 

        // ウィンドウのサイズを設定
        setSize(350, 500); 

        /* 
        ウィンドウの閉じるボタンをクリックした時の動作設定
        EXIT_ON_CLOSE を設定すると、ウィンドウを閉じるとプログラムが終了
        */
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ディスプレイの作成
        displayJLabel = new JLabel("0", JLabel.RIGHT);

        // ディスプレイのフォントを設定
        displayJLabel.setFont(new Font("Monospaced", Font.PLAIN, 32));

        // ディスプレイを上部に配置
        add(displayJLabel, BorderLayout.NORTH);
        displayJLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        displayJLabel.setPreferredSize(new Dimension(0, 90));

        // キーパッドの作成
        keypadpanel = new JPanel();

        // キーパッドのレイアウトを設定(5行4列、間隔2px)
        keypadpanel.setLayout(new GridLayout(5, 4, 2, 2)); 

        // 画面中央にパネルを配置
        add(keypadpanel, BorderLayout.CENTER);

    }

    /** 
     * ディスプレイの文字列を設定するメソッド
     * 
     * @param text ディスプレイに表示する文字列
     */
    public void setDisplay(String text) {
        displayJLabel.setText(text);
    }
    

    /**
     * コントローラをバインドするメソッド
     * @param c バインドするコントローラ
     */
    public void bindController(CalculatorController c) {
        this.controller = c;
        
        // ボタンのラベルを設定
        String[] buttonLabels = {
            "7", "8", "9", "÷",
            "4", "5", "6", "×",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C"
        };

        // ボタンを作成し、キーパッドに追加する
        for(int i = 0; i < didiButtons.length; i++) {
            didiButtons[i] = new JButton(buttonLabels[i]);
            keypadpanel.add(didiButtons[i]);
            didiButtons[i].setFont(new Font("Monospaced", Font.BOLD, 24));

            // ボタンがクリックされたときのアクションリスナーを設定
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
