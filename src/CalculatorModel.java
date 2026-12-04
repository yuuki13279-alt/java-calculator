import java.math.BigDecimal;

/**
 * 電卓の状態管理を行うクラス
 * 演算子での計算や入力データの種類などの管理を担う。
 * 
 */

public class CalculatorModel {
    private BigDecimal leftOperand = null;
    private BigDecimal rightOperand = null;
    private StringBuilder currentInput = new StringBuilder();
    private ErrorHandler eh = new ErrorHandler();
    private Operator pendingOp = null;
    private InputState state = InputState.READY;
    private static final int MAX_DIGITS = 8;

    /** エラーじゃない場合の状態 */
    private boolean canAcceptInput() {
        return state != InputState.ERROR;
    }

    /** 桁数が8桁かどうか */
    private boolean isMaxDigit() {
        String digits = currentInput.toString()
                        .replace("-", "")
                        .replace(".", "");
        if(digits.length() >= MAX_DIGITS) {
            return true;
        }
        return false;
    }

    private BigDecimal apply(Operator op, BigDecimal left, BigDecimal right) {
        BigDecimal result = BigDecimal.ZERO;

        switch (op) {
            case ADD:
                result = left.add(right);
                break;

            case SUB:
                result = left.subtract(right);
                break;

            case MUL:
                result = left.multiply(right);
                break;

            case DIV:
                try {
                    result = left.divide(right);
                } catch (ArithmeticException e) {
                    eh.handle(e);
                    state = InputState.ERROR;
                }
                break;
        }
        return result;
    }
    

    /** 数値が入力されたとき */
    public boolean appendDigit(char ch) {

        /**電卓の入力状態がエラーの時 */
        if(!canAcceptInput()) {
            return false;
        }

        /** 入力前の桁数が8桁より多いか判断 */
        if(isMaxDigit()) {
            return false;
        }

        /** 0が入力されている場合 */
        if(currentInput.toString().equals("0") 
            || currentInput.toString().equals("-0")) {
            if(ch != '.') {
                currentInput.deleteCharAt(currentInput.length() - 1);
            }
        }

        /** 入力途中の数値へ追加 */
        currentInput.append(ch);
        state = InputState.INPUT_NUMBER;
        return true;
    }

    /** 小数点が入力されたとき */
    public boolean appendDot() {

        /** 電卓の状態 */
        if(!canAcceptInput()) {
            return false;
        }
        
        /** 小数点の入力条件 */
        if(currentInput.isEmpty()) {
            return false;
        }
    
        /** 指定の記号や小数点が入っていた場合 */
        if(currentInput.toString().equals("-")) {
            return false;
        }else if(currentInput.toString().contains(".")) {
            return false;
        }

        /** 桁数制限の確認 */
        if(isMaxDigit()) {
            return false;
        }

        /**小数点の追加 */
        currentInput.append('.');
        state = InputState.INPUT_NUMBER;
        return true;

    }

    /** 演算子の入力 */
    public void inputOperator(Operator op) {
        if(!canAcceptInput()) {
            return;
        }
        if(currentInput.length() == 0) {
            if(state == InputState.READY && leftOperand != null) {
                pendingOp = op;
                state = InputState.INPUT_NUMBER;
            }else if(op == Operator.SUB && (state == InputState.READY || state == InputState.INPUT_OPERATOR)) {
                currentInput.append('-');
                state = InputState.INPUT_NUMBER;
            }else if(state == InputState.INPUT_OPERATOR) {
                pendingOp = op;
            }
            return;
        }
        if(pendingOp == null) {
            if(state == InputState.INPUT_NUMBER) {
                leftOperand = new BigDecimal(currentInput.toString());
                currentInput.setLength(0);
                pendingOp = op;
                state = InputState.INPUT_OPERATOR;
            }
            return;
        }else {
                leftOperand = apply(pendingOp, leftOperand, new BigDecimal(currentInput.toString()));

                if(!canAcceptInput()) {
                    return;
                }

                currentInput.setLength(0);
                pendingOp = op;
                state = InputState.INPUT_OPERATOR;
            }
    }

    /** ＝：イコール の入力(計算結果) */
    public void equalsOp() {
        if(currentInput.length() == 0 ||
            pendingOp == null) {
            return;
        }

        leftOperand = apply(pendingOp, leftOperand, new BigDecimal(currentInput.toString()));

        if(!canAcceptInput()) {
            return;
        }

        currentInput.setLength(0);
        rightOperand = null;
        pendingOp = null;
        state = InputState.READY;
    }


    /** 全ての状態を初期動作に戻す（リセット） */
    public void clearAll() {
        currentInput.setLength(0);
        this.state = InputState.READY;
        this.leftOperand = null;
        this.pendingOp = null;
    }

    /** 計算結果の表示 */
    public String getDisplayText() {
        if(state == InputState.ERROR) {
            return "エラー";
        }else if(currentInput.length() != 0) {
            return currentInput.toString();
        }else if(leftOperand != null ) {
            return leftOperand.toString();
        }

        return "0";
    }
}
