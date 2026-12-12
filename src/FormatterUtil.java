import java.math.BigDecimal;
import java.math.MathContext;
import java.text.DecimalFormat;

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
        // 計算結果の数字が10の8乗以上、または0.0000001以下の場合は指数表記にする
        BigDecimal abs = v.abs();
        if(abs.compareTo(new BigDecimal("100000000")) >= 0 
            || (abs.signum() != 0 && abs.compareTo(new BigDecimal("0.0000001")) < 0)) {
            String text = new DecimalFormat("0.0000000E0").format(v);
            // DecimalFormatで出力される指数表記のEを小文字に変換する
            return text.replace("E", "e");
        }else {
            // 計算結果の数字が10の8乗未満、かつ0.0000001より大きい場合は通常表記にする
            return v.stripTrailingZeros().toPlainString();
        }
    }
}
