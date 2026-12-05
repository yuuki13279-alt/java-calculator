/**
 * 
 * ErrorHandlerクラスは、例外を処理するためのクラス。
 * handleメソッドを使用して、例外のメッセージを標準エラー出力に表示し、スタックトレースを出力。
 */

public class ErrorHandler {
    /**
     * 例外を処理するメソッド
     * @param e 発生した例外
     */
    public void handle(Exception e) {
        System.err.println(e.getMessage());
        e.printStackTrace();
    }
}
