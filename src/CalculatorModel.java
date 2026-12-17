import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * 電卓の状態管理を行うクラス
 * 演算子での計算や入力データの種類などの管理を担う。
 */

public class CalculatorModel {
    private BigDecimal leftOperand = null;
    private StringBuilder currentInput = new StringBuilder();
    private ErrorHandler eh = new ErrorHandler();
    private Operator pendingOp = null;
    private InputState state = InputState.READY;
    private static final int MAX_DIGITS = 8;

    /**
     * 電卓の入力状態がエラー状態かどうかを返すメソッド
     * @return  エラー状態かどうか
     */
    private boolean canAcceptInput() {
        return state != InputState.ERROR;
    }

    /**
     * 電卓の入力状態が最大桁数に達しているかどうかを返すメソッド
     * @return  最大桁数(8桁)に達しているかどうか
     */
    private boolean isMaxDigit() {
        String digits = currentInput.toString()
                        .replace("-", "")
                        .replace(".", "");
        if(digits.length() >= MAX_DIGITS) {
            return true;
        }
        return false;
    }

    /**
     * 計算処理を行うメソッド
     * 
     * @param op 演算子
     * @param left  左辺の値
     * @param right 右辺の値
     * @return  計算結果
     */
    private BigDecimal apply(Operator op, BigDecimal left, BigDecimal right) {
        BigDecimal result = BigDecimal.ZERO;

        // 計算処理
        switch (op) {
            // 演算子が加算の場合
            case ADD:
                result = left.add(right, MathContext.DECIMAL64);
                break;

            // 演算子が減算の場合
            case SUB:
                result = left.subtract(right, MathContext.DECIMAL64);
                break;

            // 演算子が乗算の場合
            case MUL:
                result = left.multiply(right, MathContext.DECIMAL64);
                break;

            // 演算子が除算の場合
            case DIV:
                try {
                    result = left.divide(right, 16 , RoundingMode.HALF_UP);
                } catch (ArithmeticException e) {
                    eh.handle(e);
                    state = InputState.ERROR;
                }
                break;
        }
        return result;
    }

    //受け取った演算子の表示
    private String operatorSymbol(Operator op) {
        String symbol = "";
            switch (op) {
                case ADD:
                    symbol = "+";
                    break;
                case SUB:
                    symbol = "-";
                    break;
                case MUL:
                    symbol = "×";
                    break;
                case DIV:
                    symbol = "÷";
                    break;
            }
        return symbol;
    }
    

    /**
     * 数字が入力されたとき
     * 
     * @param ch 入力された数字
     * @return  入力が成功したかどうか
     */
    public boolean appendDigit(char ch) {

        // 電卓の入力状態がエラーの時
        if(!canAcceptInput()) {
            return false;
        }

        //計算結果出力後の状態の時
        if(state == InputState.READY && leftOperand != null) {
            return false;
        }

        // 入力時8桁以上かどうかの判定
        if(isMaxDigit()) {
            return false;
        }

        // 0が入力されている場合
        if(currentInput.toString().equals("0") 
            || currentInput.toString().equals("-0")) {
            // 小数点以外が入力された場合
            if(ch != '.') {
                // 0が入力されている場合、0を削除し置き換える
                currentInput.setLength(currentInput.length() - 1);
            }
        }

        // 入力された数字を追加
        currentInput.append(ch);
        state = InputState.INPUT_NUMBER;
        return true;
    }

    /**
     * 小数点が入力されたとき
     * 
     * @return 入力が成功したかどうか
     */
    public boolean appendDot() {

        // 電卓の入力状態がエラーの時
        if(!canAcceptInput()) {
            return false;
        }
        
        // 入力途中の数値が空の場合
        if(currentInput.isEmpty()) {
            // 入力途中の数値が空の場合、かつ、左辺の値が空の場合
            if(state == InputState.READY && leftOperand == null) {
                currentInput.append("0.");
                state = InputState.INPUT_NUMBER;
                return true;
            }
            return false;
        }
    
        // 指定の記号や小数点が入っていた場合
        if(currentInput.toString().equals("-")) {
            return false;
        }else if(currentInput.toString().contains(".")) {
            return false;
        }

        // 入力時8桁以上かどうかの判定
        if(isMaxDigit()) {
            return false;
        }

        // 小数点の追加
        currentInput.append('.');
        state = InputState.INPUT_NUMBER;
        return true;

    }

    /**
     * 演算子が入力されたとき
     * 
     * @param op 入力された演算子
     */
    public void inputOperator(Operator op) {
        // 電卓の入力状態がエラーの時
        if(!canAcceptInput()) {
            return;
        }

        //入力が0または-0の時
        if((currentInput.toString().equals("0") 
            || currentInput.toString().equals("-0")) && pendingOp != null) {
                return;
        }

        // 入力途中の数値が小数点(または-)で終わっている場合
        if(currentInput.toString().endsWith(".")
            || currentInput.toString().endsWith("-")) {
            return;
        }

        // 入力途中の数値が空の場合
        if(currentInput.length() == 0) {
            // 左辺の値があり、入力状態が初期状態の場合
            if(state == InputState.READY && leftOperand != null) {
                pendingOp = op;
                state = InputState.INPUT_OPERATOR;
            }
            // 演算子がマイナスの場合かつ、入力状態が初期状態の場合
            else if(op == Operator.SUB && state == InputState.READY) {
                currentInput.append('-');
                state = InputState.INPUT_NUMBER;
            }
            // 演算子入力中の状態の場合
            else if(state == InputState.INPUT_OPERATOR) {
                pendingOp = op;
            }
            return;
        }
        // 演算子が空の場合
        if(pendingOp == null) {
            // 数値入力中の状態の場合
            if(state == InputState.INPUT_NUMBER) {
                leftOperand = new BigDecimal(currentInput.toString());
                currentInput.setLength(0);
                pendingOp = op;
                state = InputState.INPUT_OPERATOR;
            }
            return;
        }else {
                leftOperand = apply(pendingOp, leftOperand, new BigDecimal(currentInput.toString()));

                // 計算結果がエラーの場合
                if(!canAcceptInput()) {
                    return;
                }

                // 計算結果がエラーじゃない場合
                currentInput.setLength(0);
                pendingOp = op;
                state = InputState.INPUT_OPERATOR;
            }
    }

    /**
     * =が入力されたとき
     */
    public void equalsOp() {
        //入力が0または-0の時
        if(currentInput.toString().equals("-0")) {
                return;
        }

        // 入力途中の数値が小数点(または-)で終わっている場合
        if(currentInput.toString().endsWith(".")
            || currentInput.toString().endsWith("-")) {
            return;
        }

        // 計算途中の数値が空の場合、または演算子が空の場合
        if(currentInput.length() == 0 ||
            pendingOp == null) {
            return;
        }

        leftOperand = apply(pendingOp, leftOperand, new BigDecimal(currentInput.toString()));

        // 計算結果がエラーの場合
        if(!canAcceptInput()) {
            return;
        }

        // 計算結果がエラーじゃない場合
        currentInput.setLength(0);
        pendingOp = null;
        state = InputState.READY;
    }


    /**
     * C(クリア)が入力されたとき
     * 電卓内部状態と画面状態を初期化
     */
    public void clearAll() {
        currentInput.setLength(0);
        this.state = InputState.READY;
        this.leftOperand = null;
        this.pendingOp = null;
    }

    /**
     * バックスペースが入力されたとき
     * 入力内容を1文字削除
     */
    public void backspace() {
        // 電卓の入力状態がエラーの時
        if(!canAcceptInput()) {
            return;
        }
        // 入力途中の数値が空の場合
        if(currentInput.length() == 0) {
            return;
        }
        
        // 入力途中の数値の最後の文字を削除
        currentInput.setLength(currentInput.length() - 1);
        // 入力途中の数値が空の場合
        if(currentInput.length() == 0) {
            // 演算子が入力されている場合
            if(pendingOp != null) {
                state = InputState.INPUT_OPERATOR;
            }
            // 演算子が入力されていない場合
            else {
                state = InputState.READY;
            }
        }
    }

    /**
     *  電卓の画面に表示する文字列を返すメソッド
     * @return  表示する文字列を返す
     */
    public String getDisplayText() {
        // 電卓の入力状態がエラーの時
        if(!canAcceptInput()) {
            return "エラー";
        }
        //演算子入力時
        else if(pendingOp != null) {

            String symbol = operatorSymbol(pendingOp);
            
            return FormatterUtil.formatForDisplay(leftOperand, MAX_DIGITS) + symbol + currentInput.toString();
        }
        // 入力途中の数値が空じゃない場合
        else if(currentInput.length() != 0) {
            return currentInput.toString();
        }
        //左辺が空じゃない場合
        else if(leftOperand != null ) {
            return FormatterUtil.formatForDisplay(leftOperand, MAX_DIGITS);
        }

        return "0";
    }
}
