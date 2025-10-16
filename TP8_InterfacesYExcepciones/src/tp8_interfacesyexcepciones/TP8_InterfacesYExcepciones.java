package tp8_interfacesyexcepciones;

import java.io.*;
import java.util.*;

interface Pagable {
    double calcularTotal();
}

interface Pago {
    void procesarPago(double monto);
}

interface PagoConDescuento extends Pago {
    double aplicarDescuento(double monto);
}

interface Notificable {
    void notificarCambio(String mensaje);
}

class Producto implements Pagable {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public double calcularTotal() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ")";
    }
}

class Cliente implements Notificable {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void notificarCambio(String mensaje) {
        System.out.println("📩 Notificación para " + nombre + ": " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }
}

class Pedido implements Pagable {
    private List<Producto> productos;
    private Cliente cliente;
    private String estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        cliente.notificarCambio("El pedido cambió a estado: " + nuevoEstado);
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    public void mostrarProductos() {
        System.out.println("Productos en el pedido:");
        for (Producto p : productos) {
            System.out.println(" - " + p);
        }
    }
}

class TarjetaCredito implements PagoConDescuento {
    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.90; // 10% de descuento
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago realizado con Tarjeta de Crédito por $" + monto);
    }
}

class PayPal implements Pago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago realizado con PayPal por $" + monto);
    }
}

class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}

public class TP8_InterfacesYExcepciones {

    public static void main(String[] args) {
        System.out.println("=== PARTE 1: INTERFACES ===");

        Cliente cliente = new Cliente("Juan Pérez");
        Pedido pedido = new Pedido(cliente);

        pedido.agregarProducto(new Producto("Mouse", 2500));
        pedido.agregarProducto(new Producto("Teclado", 5000));
        pedido.agregarProducto(new Producto("Monitor", 48000));

        pedido.mostrarProductos();
        System.out.println("Total sin descuento: $" + pedido.calcularTotal());

        PagoConDescuento pagoTarjeta = new TarjetaCredito();
        double totalConDescuento = pagoTarjeta.aplicarDescuento(pedido.calcularTotal());
        pagoTarjeta.procesarPago(totalConDescuento);

        pedido.cambiarEstado("Pagado");

        System.out.println("\n=== PARTE 2: EXCEPCIONES ===");

        try {
            int a = 10, b = 0;
            System.out.println("Resultado: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir por cero.");
        }

        try {
            int numero = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Error: formato de número inválido.");
        }

        try (Scanner sc = new Scanner(new File("archivo_inexistente.txt"))) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        }

        try {
            validarEdad(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader("archivo.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error de lectura de archivo: " + e.getMessage());
        }

        System.out.println("\nPrograma finalizado correctamente.");
    }

    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad fuera de rango permitido (0-120).");
        }
    }
}
