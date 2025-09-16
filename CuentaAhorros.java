
package herencia;
public class CuentaAhorros extends cuentaBancaria {

    private Long tasaInteres;

    public CuentaAhorros(String titular, Long saldo, Long numero, Long tasaInteres){
        super(titular, saldo, numero);
        this.tasaInteres = tasaInteres;
    }

    public void getInformacion() {
        System.out.println("--------");
        System.out.println("Titular: " + getTitular());
        System.out.println("Número Cuenta: " + getNumero());
        System.out.println("Saldo: " + getSaldo());
        System.out.println("Tasa de Interés: " + this.tasaInteres);
        System.out.println("--------");
    }
}