package herencia;

public class cuentaBancaria {
    private String titular;
    private Long saldo;
    private Long numero;

    public cuentaBancaria(String titular, Long saldo, Long numero) {
        this.titular = titular;
        this.saldo = saldo;
        this.numero = numero;
    }

    public String getTitular() {
    return titular;
    }

    public Long getSaldo() {
        return saldo;
    }

    public Long getNumero() {
        return numero;
    }
}