public class Cuenta {
    private int numeroCuenta;
    private double saldo;
    private Cliente titular;
    public Cuenta(int numeroCuenta, double saldo, Cliente titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }
    public int getNumeroCuenta() {
        return numeroCuenta;
    }
    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public Cliente getTitular() {
        return titular;
    }
    public void setTitular(Cliente titular) {
        this.titular = titular;
    }
    public void ingreso(double cantidad){
        if(cantidad<0){
            System.out.println("La cantidad no puede ser negativa");
            return;
        }
        if (cantidad>saldo){
            System.out.println("No hay suficiente saldo");
        }
            saldo += cantidad;
            System.out.println("Se ha ingresado la cantidad de "+cantidad+"€");
    }
    public void retiro(double cantidad){
        if(cantidad<0){
            System.out.println("La cantidad no puede ser negativa");
        }else{
            saldo += cantidad;
            System.out.println("Se ha retirado la cantidad de "+cantidad+"€");
        }
    }
    @Override
    public String toString() {
        return "Cuenta [numeroCuenta=" + numeroCuenta + ", saldo=" + saldo + ", titular=" + titular + "]";
    }
    
}
