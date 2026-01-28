package levi.calcolatrice.model;

public enum Operatore {
    ADD('+', 1,true), SUB('-',1,true),
    MULT('*', 2,true), DIV('/', 2,true),
    POW('^', 3,false);
    private char simbolo;
    private int precedenza;
    private boolean left;

    Operatore(char simbolo, int precedenza, boolean left) {
        this.simbolo = simbolo;
        this.precedenza = precedenza;
        this.left = left;
    }

    public int getprecedenza() {
        return precedenza;
    }

    public boolean isLeft() {
        return left;
    }

    @Override
    public String toString() {
        return Character.toString(simbolo);
    }
}