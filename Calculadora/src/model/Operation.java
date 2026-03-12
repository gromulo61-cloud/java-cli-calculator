package model;


public class Operation {
    private int num1;
    private int num2;
    private String tipo;
    private int resultado;

    public Operation(int num1, int num2, String tipo, int resultado) {
        this.num1 = num1;
        this.num2 = num2;
        this.tipo = tipo;
        this.resultado = resultado;
    }

    public int getNum1() {
        return num1;
    }

    public int getNum2() {
        return num2;
    }

    public String getTipo() {
        return tipo;
    }

    public int getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        return num1 + " " + tipo + " " + num2 + " = " + resultado;
    }
}
