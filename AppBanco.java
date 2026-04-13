import java.time.LocalDate;

public class AppBanco {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("12345a", "Angel", "Rodriguez Delgado", "Calle Pera", "Madrid", LocalDate.of(2010, 02, 02));
        System.out.println(c1.getDireccion());
        System.out.println(c1.getApellidos());
        Cuenta cuenta1 = new Cuenta(122545, 118565.5, c1);
        System.out.println(cuenta1);
        System.out.println("Fin de programa");
        cuenta1.ingreso(1000);
        cuenta1.retiro(100);
        System.out.println("El saldo actual es"+ cuenta1.getSaldo());
    }
}
