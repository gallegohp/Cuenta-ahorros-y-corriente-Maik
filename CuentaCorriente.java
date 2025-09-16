package herencia;
public class CuentaCorriente extends cuentaBancaria {

    private Long tasaGiro;

    public CuentaCorriente(String titular, Long saldo, Long numero, Long tasaGiro){
        super(titular, saldo, numero);
        this.tasaGiro = tasaGiro;
    }

    public void getInformacion() {
        System.out.println("--------");
        System.out.println("Titular: " + getTitular());
        System.out.println("Número Cuenta: " + getNumero());
        System.out.println("Saldo: " + getSaldo());
        System.out.println("Tasa de Giro: " + this.tasaGiro);
        System.out.println("--------");
    }
}