import java.math.BigDecimal;
import java.math.MathContext;

/**
 * 計算結果の数字を、電卓の画面に表示するための文字列に整えるクラス
 */

public class FormatterUtil {

    /**
     * 計算結果の数字を、電卓の画面に表示するための文字列に整えるメソッド
     * @param v 整えたい計算結果の数字
     * @param maxDigits 最大桁数
     * 
     * @return  表示用に整えた文字列
     */
    public static String formatForDisplay(BigDecimal v, int maxDigits) {
        // 計算結果の数字が最大桁数を超えている場合
        if(v.precision() > maxDigits) {
            v = v.round(new MathContext(maxDigits));
        }
        return v.toString();
    }
}
