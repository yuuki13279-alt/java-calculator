# Java Calculator

## 概要
Java Swing で作成した電卓アプリ。
研修課題として、画面（view）・入力の振り分け（Conroller）・計算と状態管理（Model）をクラスごとに分けて実装。
計算には BigDecimal を使い、入力状態は InputState 列挙型で管理。

## 機能

- 四則演算（左から右へ順に計算）.
- 計算には BigDecimal を使用.
- 入力は最大8桁（小数点とマイナス記号は桁数に含まない）.
- 8桁を超える計算結果は指数表記（有効数字8桁に丸める）.
- 0で割ると「エラー」と表示され、Cで復帰.
- 「=」の後に演算子を押すと、結果を引き継いで計算を継続.
- キーボード入力対応（任意拡張）：0-9、.、+、-、*、/、Enter、Backspace、Escape.

## クラス構成

- CalculatorApp：起動クラス.
- CalculatorFrame：画面（GUI）.
- CalculatorController：入力の振り分け.
- CalculatorModel：計算と状態管理.
- FormatterUtil：表示用に数値を整形.
- ErrorHandler：例外のログ出力.
- Operator / InputState：列挙型.

## 実行方法
CalculatorApp を実行
