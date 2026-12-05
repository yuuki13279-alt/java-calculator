/**
 * 電卓の外部操作をコントロールするクラス
 * モデルの操作とフレームの画面表示の更新を行う
 */

public class CalculatorController {
    private CalculatorModel model;
    private CalculatorFrame view;

    /** 
     * モデルとフレームの初期化
     * 
     * @param model 電卓計算モデル
     * @param view 電卓のGUI
     */
    public CalculatorController(CalculatorModel model, CalculatorFrame view) {
        this.model = model;
        this.view = view;
    }

    /** 
     * 数字キー入力時 
     * 
     * @param ch 入力された数字
    */
    public void onDigit(char ch) {
        model.appendDigit(ch);
        view.setDisplay(model.getDisplayText());
    }

    /** 小数点入力時 */
    public void onDot(){
        model.appendDot();
        view.setDisplay(model.getDisplayText());
    }

    /** 
     * 演算子入力時
     * 
     * @param op 入力された演算子
     */
    public void onOperator(Operator op) {
        model.inputOperator(op);
        view.setDisplay(model.getDisplayText());
    }

    /** 
     * ＝(イコール)入力時 
     * 計算結果の反映
     */
    public void onEquals() {
        model.equalsOp();
        view.setDisplay(model.getDisplayText());
    }

    /** 
     * C(クリア)入力時 
     * 電卓内部状態と画面状態を初期化
     */
    public void onClear() {
        model.clearAll();
        view.setDisplay(model.getDisplayText());
    }

    /** 
     * バックスペース入力時 
     * 入力内容を1文字削除
     */
    public void onBackspace() {
        model.backspace();
        view.setDisplay(model.getDisplayText());
    }
}
