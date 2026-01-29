import java.util.Scanner;

public class EnvioEcommerce {

    // 1. validarPeso
    public static boolean validarPeso(double peso) {
        return peso > 0 && peso <= 50;
    }

    // 2. calcularTarifaBase
    public static double calcularTarifaBase(double peso) {
        double tarifa;

        if (peso <= 1) {
            tarifa = 5;
        } else if (peso <= 5) {
            tarifa = 10;
        } else if (peso <= 20) {
            tarifa = 20;
        } else {
            tarifa = 50;
        }

        return tarifa;
    }

    // 3. calcularRecargoDistancia
    public static double calcularRecargoDistancia(int km) {
        double recargo;

        if (km <= 10) {
            recargo = 0;
        } else if (km <= 50) {
            recargo = 5;
        } else if (km <= 200) {
            recargo = 15;
        } else {
            recargo = 30;
        }

        return recargo;
    }

    // 4. calcularRecargoTipo
    // Si el tipo no es válido, devolvemos -1 para que el main sepa que hay error.
    public static double calcularRecargoTipo(String tipo) {
        double recargo;

        switch (tipo.toLowerCase()) {
            case "normal":
                recargo = 0;
                break;
            case "express":
                recargo = 15;
                break;
            case "prioritario":
                recargo = 30;
                break;
            default:
                recargo = -1;
        }

        return recargo;
    }

    // 5. generarResumen
    public static String generarResumen(double peso,
                                        int km,
                                        String tipo,
                                        double tarifaBase,
                                        double recargoDistancia,
                                        double recargoTipo) {

        double total = tarifaBase + recargoDistancia + recargoTipo;

        // Línea separadora con for
        String linea = "";
        for (int i = 0; i < 30; i++) {
            linea = linea + "-";
        }

        String resumen = linea + "\n";
        resumen = resumen + "RESUMEN DEL ENVÍO\n";
        resumen = resumen + linea + "\n";
        resumen = resumen + "Peso del paquete: " + peso + " kg\n";
        resumen = resumen + "Distancia: " + km + " km\n";
        resumen = resumen + "Tipo de envío: " + tipo + "\n\n";
        resumen = resumen + "Tarifa base: " + tarifaBase + " USD\n";
        resumen = resumen + "Recargo por distancia: " + recargoDistancia + " USD\n";
        resumen = resumen + "Recargo por tipo: " + recargoTipo + " USD\n";
        resumen = resumen + linea + "\n";
        resumen = resumen + "TOTAL A PAGAR: " + total + " USD\n";
        resumen = resumen + linea;

        return resumen;
    }

    // 6. main solo controla el flujo
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double peso;
        int distancia;
        String tipoEnvio;

        // 1. Pedir peso con do-while hasta que sea válido
        do {
            System.out.print("Ingresa el peso del paquete (kg, máximo 50): ");
            peso = scanner.nextDouble();
            if (!validarPeso(peso)) {
                System.out.println("Peso inválido. Debe ser mayor que 0 y menor o igual a 50.");
            }
        } while (!validarPeso(peso));

        // 2. Pedir distancia (entero positivo)
        System.out.print("Ingresa la distancia en km: ");
        distancia = scanner.nextInt();

        // Consumir salto de línea pendiente
        scanner.nextLine();

        // 3. Pedir tipo de envío hasta que sea válido
        double recargoTipo;
        do {
            System.out.print("Ingresa el tipo de envío (normal, express, prioritario): ");
            tipoEnvio = scanner.nextLine();
            recargoTipo = calcularRecargoTipo(tipoEnvio);

            if (recargoTipo == -1) {
                System.out.println("Tipo de envío inválido. Intenta de nuevo.");
            }
        } while (recargoTipo == -1);

        // 4. Calcular partes y generar resumen
        double tarifaBase = calcularTarifaBase(peso);
        double recargoDistancia = calcularRecargoDistancia(distancia);

        String resumen = generarResumen(
                peso,
                distancia,
                tipoEnvio,
                tarifaBase,
                recargoDistancia,
                recargoTipo
        );

        // 5. Imprimir resumen final
        System.out.println();
        System.out.println(resumen);

        scanner.close();
    }
}
