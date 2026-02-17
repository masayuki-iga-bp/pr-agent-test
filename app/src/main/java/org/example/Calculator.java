package org.example;

public class Calculator {
    // 問題: JavaDocなし、例外処理なし
    public int divide(int a, int b) {
        return a / b;
    }
    
    // 問題: マジックナンバー、nullチェックなし
    public int getLength(String text) {
        if (text.length() > 100) {
            return 100;
        }
        return text.length();
    }
}
