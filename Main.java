import java.util.Scanner;

class Vehiculo {
    private String marca;
    private String modelo;
    private String cilindrada;
    private String tipoCombustible;
    private int capacidadPasajeros;

    public Vehiculo(String marca, String modelo, String cilindrada, String tipoCombustible, int capacidadPasajeros) {
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
        this.tipoCombustible = tipoCombustible;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public void imprimirDatos() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Cilindrada: " + cilindrada);
        System.out.println("Tipo de Combustible: " + tipoCombustible);
        System.out.println("Capacidad en pasajeros: " + capacidadPasajeros);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese los datos del vehículo:");
        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Cilindrada: ");
        String cilindrada = scanner.nextLine();

        System.out.print("Tipo de combustible: ");
        String tipoCombustible = scanner.nextLine();

        System.out.print("Capacidad de pasajeros: ");
        int capacidadPasajeros = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        Vehiculo vehiculo = new Vehiculo(marca, modelo, cilindrada, tipoCombustible, capacidadPasajeros);

        System.out.println("\nIngrese los datos de la compra:");
        System.out.print("Valor de la compra: $");
        double valorCompra = scanner.nextDouble();

        System.out.print("Kilómetros recorridos: ");
        double kilometros = scanner.nextDouble();

        double costoTotal;

        if (valorCompra > 50000) {
            costoTotal = valorCompra;
            System.out.println("\nLa repartición es gratis.");
        } else if (valorCompra >= 25000 && valorCompra <= 49999) {
            costoTotal = valorCompra + (kilometros * 150);
            System.out.println("\nSe cobra $150 por cada kilómetro recorrido.");
        } else {
            costoTotal = valorCompra + (kilometros * 300);
            System.out.println("\nSe cobra $300 por cada kilómetro recorrido.");
        }

        System.out.println("\nResumen de la compra:");
        System.out.println("------------------------");
        System.out.println("Datos del vehículo:");
        vehiculo.imprimirDatos();
        System.out.println("------------------------");
        System.out.println("Detalle de la compra:");
        System.out.println("Valor de la compra: $" + valorCompra);
        System.out.println("Kilómetros recorridos: " + kilometros);
        System.out.println("Costo total: $" + costoTotal);
        System.out.println("------------------------");
    }
}
    