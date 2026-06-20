import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LaboratorioNumerosReales {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<String> historial = new ArrayList<>();

    public static void main(String[] args) {
        ejecutarMenu();
        scanner.close();
    }

    private static void ejecutarMenu() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ", 0, 10);
            System.out.println();

            switch (opcion) {
                case 1:
                    mostrarClasificacionNumerosReales();
                    break;
                case 2:
                    clasificarNumero();
                    break;
                case 3:
                    convertirFraccionADecimal();
                    break;
                case 4:
                    convertirDecimalFinitoAFraccion();
                    break;
                case 5:
                    convertirDecimalPeriodicoAFraccion();
                    break;
                case 6:
                    calcularOpuesto();
                    break;
                case 7:
                    calcularValorAbsoluto();
                    break;
                case 8:
                    practicarPropiedadesSuma();
                    break;
                case 9:
                    resolverCuestionarioInteractivo();
                    break;
                case 10:
                    exportarResumen();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

            if (opcion != 0) {
                pausar();
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        limpiarPantallaVisual();
        System.out.println("=================================================");
        System.out.println("          LABORATORIO DE NÚMEROS REALES");
        System.out.println("=================================================");
        System.out.println("1. Ver clasificación de los números reales");
        System.out.println("2. Clasificar un número");
        System.out.println("3. Convertir fracción a decimal");
        System.out.println("4. Convertir decimal finito a fracción");
        System.out.println("5. Convertir decimal periódico a fracción");
        System.out.println("6. Calcular opuesto e inverso aditivo");
        System.out.println("7. Calcular valor absoluto");
        System.out.println("8. Practicar propiedades de la suma");
        System.out.println("9. Resolver cuestionario interactivo");
        System.out.println("10. Exportar resumen");
        System.out.println("0. Salir");
        System.out.println("=================================================");
    }

    private static void mostrarClasificacionNumerosReales() {
        mostrarTitulo("Clasificación de los números reales");

        System.out.println("Números reales");
        System.out.println("├── Números racionales");
        System.out.println("│   ├── Naturales: 1, 2, 3, 4, ...");
        System.out.println("│   ├── Enteros: ..., -3, -2, -1, 0, 1, 2, 3, ...");
        System.out.println("│   ├── Fraccionarios: 1/2, -7/3, 5/8");
        System.out.println("│   ├── Decimales finitos: 0.5, 2.625, -4.75");
        System.out.println("│   └── Decimales periódicos: 0.(3), 1.70(370)");
        System.out.println("└── Números irracionales");
        System.out.println("    ├── No pueden escribirse como fracción exacta de enteros");
        System.out.println("    └── Ejemplos: π, e, √2, √3");
        System.out.println();
        System.out.println("Todo número racional o irracional pertenece al conjunto de los números reales.");

        historial.add("Consulta: clasificación de números reales.");
    }

    private static void clasificarNumero() {
        mostrarTitulo("Clasificar un número");

        System.out.println("Puedes ingresar ejemplos como:");
        System.out.println("12, -5, 0, 3/7, -1/2, 2.625, pi, e, sqrt(2), sqrt(9)");
        System.out.println();

        String entrada = leerTexto("Número a clasificar: ").toLowerCase().replace(" ", "");
        String resultado;

        try {
            resultado = obtenerClasificacion(entrada);
        } catch (Exception error) {
            resultado = "No fue posible clasificar la entrada. Revisa el formato.";
        }

        System.out.println();
        System.out.println(resultado);
        historial.add("Clasificación | entrada = " + entrada + " | resultado = " + resultado.replace("\n", " "));
    }

    private static String obtenerClasificacion(String entrada) {
        if (entrada.equals("pi") || entrada.equals("π") || entrada.equals("e")) {
            return "Clasificación: irracional y real.\nMotivo: es una constante que no puede expresarse como cociente exacto de dos enteros.";
        }

        if (entrada.startsWith("sqrt(") && entrada.endsWith(")")) {
            String contenido = entrada.substring(5, entrada.length() - 1);
            BigInteger numero = new BigInteger(contenido);
            BigInteger raiz = raizEntera(numero);

            if (raiz.multiply(raiz).equals(numero)) {
                return "Clasificación: natural, entero, racional y real.\nMotivo: la raíz es exacta: √" + numero + " = " + raiz + ".";
            }

            return "Clasificación: irracional y real.\nMotivo: la raíz no es exacta.";
        }

        if (entrada.contains("/")) {
            Fraccion fraccion = Fraccion.desdeTexto(entrada);
            return "Clasificación: racional y real.\nMotivo: puede expresarse como cociente de enteros.\nFracción simplificada: " + fraccion;
        }

        if (entrada.contains(".") || entrada.contains(",")) {
            Fraccion fraccion = convertirDecimalFinito(entrada);
            return "Clasificación: racional y real.\nMotivo: es un decimal finito.\nFracción equivalente: " + fraccion;
        }

        BigInteger entero = new BigInteger(entrada);

        if (entero.compareTo(BigInteger.ONE) >= 0) {
            return "Clasificación: natural, entero, racional y real.";
        }

        if (entero.equals(BigInteger.ZERO)) {
            return "Clasificación: entero, racional y real.\nNota: en este laboratorio se maneja 0 como entero y racional.";
        }

        return "Clasificación: entero, racional y real.";
    }

    private static void convertirFraccionADecimal() {
        mostrarTitulo("Convertir fracción a decimal");

        String texto = leerTexto("Ingresa una fracción, por ejemplo 3/7 o -1/2: ");

        try {
            Fraccion fraccion = Fraccion.desdeTexto(texto);
            String decimal = decimalConPeriodo(fraccion);

            System.out.println("Fracción simplificada: " + fraccion);
            System.out.println("Representación decimal: " + decimal);

            if (decimal.contains("(")) {
                System.out.println("Tipo: decimal periódico.");
            } else {
                System.out.println("Tipo: decimal finito.");
            }

            historial.add("Fracción a decimal | " + fraccion + " = " + decimal);
        } catch (Exception error) {
            System.out.println("No fue posible convertir la fracción. Revisa el formato.");
        }
    }

    private static void convertirDecimalFinitoAFraccion() {
        mostrarTitulo("Convertir decimal finito a fracción");

        String decimal = leerTexto("Ingresa un decimal finito, por ejemplo 2.625 o -0.5: ");

        try {
            Fraccion fraccion = convertirDecimalFinito(decimal);

            System.out.println("Decimal: " + decimal);
            System.out.println("Fracción equivalente: " + fraccion);

            historial.add("Decimal finito a fracción | " + decimal + " = " + fraccion);
        } catch (Exception error) {
            System.out.println("No fue posible convertir el decimal. Revisa el formato.");
        }
    }

    private static void convertirDecimalPeriodicoAFraccion() {
        mostrarTitulo("Convertir decimal periódico a fracción");

        System.out.println("Este módulo trabaja con decimales periódicos puros o mixtos.");
        System.out.println("Ejemplo puro: 0.(3), parte entera 0, anteperiodo vacío, periodo 3.");
        System.out.println("Ejemplo mixto: 1.70(370), parte entera 1, anteperiodo 70, periodo 370.");
        System.out.println();

        int signo = 1;
        String enteroTexto = leerTexto("Parte entera: ");

        if (enteroTexto.startsWith("-")) {
            signo = -1;
            enteroTexto = enteroTexto.substring(1);
        }

        String anteperiodo = leerTextoOpcional("Anteperiodo sin repetir. Presiona Enter si no tiene: ");
        String periodo = leerTexto("Periodo que se repite: ");

        if (!esNumeroEnteroNoNegativo(enteroTexto) || !esNumeroEnteroNoNegativo(anteperiodo, true) || !esNumeroEnteroNoNegativo(periodo)) {
            System.out.println("Formato no válido. Usa sólo dígitos.");
            return;
        }

        try {
            Fraccion fraccion = fraccionDesdePeriodico(signo, enteroTexto, anteperiodo, periodo);
            System.out.println("Fracción equivalente: " + fraccion);
            historial.add("Decimal periódico a fracción | entero = " + (signo < 0 ? "-" : "") + enteroTexto + ", anteperiodo = " + anteperiodo + ", periodo = " + periodo + " -> " + fraccion);
        } catch (Exception error) {
            System.out.println("No fue posible convertir el decimal periódico.");
        }
    }

    private static Fraccion fraccionDesdePeriodico(int signo, String enteroTexto, String anteperiodo, String periodo) {
        BigInteger entero = new BigInteger(enteroTexto);
        BigInteger ante = anteperiodo.isEmpty() ? BigInteger.ZERO : new BigInteger(anteperiodo);
        BigInteger per = new BigInteger(periodo);

        int longitudAnteperiodo = anteperiodo.length();
        int longitudPeriodo = periodo.length();

        BigInteger diezAnte = BigInteger.TEN.pow(longitudAnteperiodo);
        BigInteger nuevesPeriodo = BigInteger.TEN.pow(longitudPeriodo).subtract(BigInteger.ONE);
        BigInteger denominador = diezAnte.multiply(nuevesPeriodo);

        BigInteger numerador = entero.multiply(denominador);
        numerador = numerador.add(ante.multiply(nuevesPeriodo));
        numerador = numerador.add(per);

        if (signo < 0) {
            numerador = numerador.negate();
        }

        return new Fraccion(numerador, denominador);
    }

    private static void calcularOpuesto() {
        mostrarTitulo("Opuesto e inverso aditivo");

        System.out.println("El opuesto o inverso aditivo de un número es aquel que al sumarse con el original da 0.");
        System.out.println();

        String entrada = leerTexto("Ingresa un número o fracción: ");

        try {
            Fraccion numero = convertirEntradaAFraccion(entrada);
            Fraccion opuesto = numero.negativo();

            System.out.println("Número: " + numero);
            System.out.println("Opuesto: " + opuesto);
            System.out.println("Comprobación: " + numero + " + (" + opuesto + ") = 0");

            historial.add("Opuesto | número = " + numero + " | opuesto = " + opuesto);
        } catch (Exception error) {
            System.out.println("No fue posible calcular el opuesto. Revisa el formato.");
        }
    }

    private static void calcularValorAbsoluto() {
        mostrarTitulo("Valor absoluto");

        System.out.println("El valor absoluto representa la distancia de un número al cero.");
        System.out.println("Puedes ingresar enteros, decimales o fracciones.");
        System.out.println();

        String entrada = leerTexto("Número: ");

        try {
            Fraccion numero = convertirEntradaAFraccion(entrada);
            Fraccion absoluto = numero.valorAbsoluto();

            System.out.println("|" + numero + "| = " + absoluto);
            historial.add("Valor absoluto | |" + numero + "| = " + absoluto);
        } catch (Exception error) {
            System.out.println("No fue posible calcular el valor absoluto. Revisa el formato.");
        }
    }

    private static void practicarPropiedadesSuma() {
        mostrarTitulo("Propiedades de la suma");

        System.out.println("Selecciona el ejemplo que deseas analizar:");
        System.out.println("1. 41 + 27 - 27");
        System.out.println("2. 25 x 423 / 423");
        System.out.println("3. 31(42 + 5)");
        System.out.println("4. Crear mi propio ejemplo de suma");

        int opcion = leerEntero("Opción: ", 1, 4);

        switch (opcion) {
            case 1:
                System.out.println("41 + 27 - 27 = 41");
                System.out.println("Propiedad: inverso aditivo. Sumar y restar el mismo número conserva el valor inicial.");
                historial.add("Propiedad revisada: inverso aditivo con 41 + 27 - 27.");
                break;
            case 2:
                System.out.println("25 x 423 / 423 = 25");
                System.out.println("Propiedad: inverso multiplicativo aplicado como división entre el mismo factor.");
                historial.add("Propiedad revisada: inverso multiplicativo con 25 x 423 / 423.");
                break;
            case 3:
                System.out.println("31(42 + 5) = 31·42 + 31·5");
                System.out.println("Propiedad: distributiva.");
                historial.add("Propiedad revisada: distributiva con 31(42 + 5).");
                break;
            case 4:
                practicarSumaPersonalizada();
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    private static void practicarSumaPersonalizada() {
        System.out.println("Analizaremos a + b y b + a.");
        Fraccion a = convertirEntradaAFraccion(leerTexto("Valor de a: "));
        Fraccion b = convertirEntradaAFraccion(leerTexto("Valor de b: "));

        Fraccion suma1 = a.sumar(b);
        Fraccion suma2 = b.sumar(a);

        System.out.println("a + b = " + suma1);
        System.out.println("b + a = " + suma2);
        System.out.println("Propiedad: conmutativa de la suma.");

        historial.add("Propiedad conmutativa | " + a + " + " + b + " = " + suma1 + " y " + b + " + " + a + " = " + suma2);
    }

    private static void resolverCuestionarioInteractivo() {
        mostrarTitulo("Cuestionario interactivo");

        Pregunta[] preguntas = obtenerPreguntas();
        int aciertos = 0;

        for (int i = 0; i < preguntas.length; i++) {
            Pregunta pregunta = preguntas[i];

            System.out.println();
            System.out.println("Pregunta " + (i + 1) + " de " + preguntas.length);
            System.out.println(pregunta.texto);

            for (int j = 0; j < pregunta.opciones.length; j++) {
                char letra = (char) ('A' + j);
                System.out.println(letra + ") " + pregunta.opciones[j]);
            }

            String respuesta = leerRespuestaOpcion("Tu respuesta: ", pregunta.opciones.length);

            if (respuesta.equals(pregunta.respuestaCorrecta)) {
                System.out.println("Correcto.");
                aciertos++;
            } else {
                System.out.println("Incorrecto. Respuesta correcta: " + pregunta.respuestaCorrecta);
            }
        }

        int errores = preguntas.length - aciertos;
        double calificacion = (aciertos * 10.0) / preguntas.length;

        System.out.println();
        System.out.println("Resultado final");
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Errores: " + errores);
        System.out.printf("Calificación: %.2f / 10%n", calificacion);

        historial.add("Cuestionario interactivo | aciertos = " + aciertos + " de " + preguntas.length + " | calificación = " + String.format("%.2f", calificacion));
    }

    private static Pregunta[] obtenerPreguntas() {
        return new Pregunta[]{
                new Pregunta(
                        "¿Cuál de los siguientes números es irracional?",
                        new String[]{"3/7", "-5", "√2", "2.625"},
                        "C"
                ),
                new Pregunta(
                        "¿Cuál es la representación decimal de -1/2?",
                        new String[]{"-0.5", "0.5", "-2", "0.(5)"},
                        "A"
                ),
                new Pregunta(
                        "¿Qué tipo de decimal es 3/7?",
                        new String[]{"Finito", "Periódico", "Entero", "Natural"},
                        "B"
                ),
                new Pregunta(
                        "¿Cuál es la fracción equivalente de 2.625?",
                        new String[]{"21/8", "8/21", "2625/100", "25/8"},
                        "A"
                ),
                new Pregunta(
                        "¿Cuál es el opuesto de -41?",
                        new String[]{"-41", "0", "41", "1/41"},
                        "C"
                ),
                new Pregunta(
                        "¿Qué indica el valor absoluto?",
                        new String[]{"La distancia de un número al cero", "El signo negativo", "El denominador de una fracción", "Una raíz exacta"},
                        "A"
                ),
                new Pregunta(
                        "¿Cuál propiedad se muestra en a + b = b + a?",
                        new String[]{"Asociativa", "Conmutativa", "Distributiva", "Clausurativa"},
                        "B"
                ),
                new Pregunta(
                        "¿A qué conjunto pertenece 0?",
                        new String[]{"Enteros", "Sólo irracionales", "Sólo naturales", "Ninguno"},
                        "A"
                )
        };
    }

    private static void exportarResumen() {
        mostrarTitulo("Exportar resumen");

        String archivo = "resumen_numeros_reales.txt";

        try (
                PrintWriter writer = new PrintWriter(
                        new OutputStreamWriter(
                                new FileOutputStream(archivo),
                                StandardCharsets.UTF_8
                        )
                )
        ) {
            writer.print(generarResumen());
            System.out.println("Resumen exportado correctamente en: " + archivo);
        } catch (IOException error) {
            System.out.println("No fue posible exportar el resumen.");
        }
    }

    private static String generarResumen() {
        StringBuilder resumen = new StringBuilder();

        resumen.append("LABORATORIO DE NÚMEROS REALES\n");
        resumen.append("========================================\n\n");
        resumen.append("Descripción:\n");
        resumen.append("Aplicación de consola en Java para practicar clasificación de números reales, conversiones, opuestos, valor absoluto, propiedades y cuestionario interactivo.\n\n");
        resumen.append("Historial de uso:\n");
        resumen.append("----------------------------------------\n");

        if (historial.isEmpty()) {
            resumen.append("Sin acciones registradas.\n");
        } else {
            for (String entrada : historial) {
                resumen.append("- ").append(entrada).append("\n");
            }
        }

        return resumen.toString();
    }

    private static String decimalConPeriodo(Fraccion fraccion) {
        BigInteger numerador = fraccion.numerador;
        BigInteger denominador = fraccion.denominador;

        if (numerador.equals(BigInteger.ZERO)) {
            return "0";
        }

        boolean negativo = numerador.signum() < 0;
        numerador = numerador.abs();

        BigInteger parteEntera = numerador.divide(denominador);
        BigInteger residuo = numerador.remainder(denominador);

        StringBuilder resultado = new StringBuilder();

        if (negativo) {
            resultado.append("-");
        }

        resultado.append(parteEntera);

        if (residuo.equals(BigInteger.ZERO)) {
            return resultado.toString();
        }

        resultado.append(".");

        Map<BigInteger, Integer> posiciones = new HashMap<>();
        StringBuilder decimales = new StringBuilder();

        while (!residuo.equals(BigInteger.ZERO)) {
            if (posiciones.containsKey(residuo)) {
                int inicioPeriodo = posiciones.get(residuo);
                decimales.insert(inicioPeriodo, "(");
                decimales.append(")");
                break;
            }

            posiciones.put(residuo, decimales.length());
            residuo = residuo.multiply(BigInteger.TEN);
            BigInteger digito = residuo.divide(denominador);
            decimales.append(digito);
            residuo = residuo.remainder(denominador);
        }

        resultado.append(decimales);
        return resultado.toString();
    }

    private static Fraccion convertirEntradaAFraccion(String entrada) {
        entrada = entrada.trim().replace(",", ".");

        if (entrada.contains("/")) {
            return Fraccion.desdeTexto(entrada);
        }

        if (entrada.equalsIgnoreCase("pi") || entrada.equalsIgnoreCase("π")) {
            return Fraccion.desdeDouble(Math.PI);
        }

        if (entrada.equalsIgnoreCase("e")) {
            return Fraccion.desdeDouble(Math.E);
        }

        if (entrada.contains(".")) {
            return convertirDecimalFinito(entrada);
        }

        return new Fraccion(new BigInteger(entrada), BigInteger.ONE);
    }

    private static Fraccion convertirDecimalFinito(String decimalTexto) {
        decimalTexto = decimalTexto.trim().replace(",", ".");
        BigDecimal decimal = new BigDecimal(decimalTexto).stripTrailingZeros();

        BigInteger numerador = decimal.unscaledValue();
        BigInteger denominador = BigInteger.TEN.pow(Math.max(decimal.scale(), 0));

        return new Fraccion(numerador, denominador);
    }

    private static BigInteger raizEntera(BigInteger numero) {
        if (numero.signum() < 0) {
            throw new IllegalArgumentException("No se calcula raíz real de número negativo.");
        }

        BigInteger izquierda = BigInteger.ZERO;
        BigInteger derecha = numero;
        BigInteger dos = BigInteger.valueOf(2);

        while (izquierda.compareTo(derecha) <= 0) {
            BigInteger medio = izquierda.add(derecha).divide(dos);
            BigInteger cuadrado = medio.multiply(medio);

            int comparacion = cuadrado.compareTo(numero);

            if (comparacion == 0) {
                return medio;
            }

            if (comparacion < 0) {
                izquierda = medio.add(BigInteger.ONE);
            } else {
                derecha = medio.subtract(BigInteger.ONE);
            }
        }

        return derecha;
    }

    private static boolean esNumeroEnteroNoNegativo(String texto) {
        return esNumeroEnteroNoNegativo(texto, false);
    }

    private static boolean esNumeroEnteroNoNegativo(String texto, boolean permiteVacio) {
        if (texto.isEmpty()) {
            return permiteVacio;
        }

        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private static String leerRespuestaOpcion(String mensaje, int totalOpciones) {
        while (true) {
            String respuesta = leerTexto(mensaje).toUpperCase();

            if (respuesta.length() == 1) {
                char letra = respuesta.charAt(0);
                char limite = (char) ('A' + totalOpciones - 1);

                if (letra >= 'A' && letra <= limite) {
                    return respuesta;
                }
            }

            System.out.println("Respuesta no válida. Ingresa una letra entre A y " + (char) ('A' + totalOpciones - 1) + ".");
        }
    }

    private static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                int numero = Integer.parseInt(entrada);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.printf("Ingresa un número entre %d y %d.%n", minimo, maximo);
            } catch (NumberFormatException error) {
                System.out.println("Entrada no válida. Ingresa un número entero.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        String entrada;

        do {
            System.out.print(mensaje);
            entrada = scanner.nextLine().trim();

            if (entrada.isEmpty()) {
                System.out.println("Este campo no puede quedar vacío.");
            }
        } while (entrada.isEmpty());

        return entrada;
    }

    private static String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private static void mostrarTitulo(String titulo) {
        System.out.println("-------------------------------------------------");
        System.out.println(titulo.toUpperCase());
        System.out.println("-------------------------------------------------");
    }

    private static void pausar() {
        System.out.println("\nPresiona Enter para volver al menú principal...");
        scanner.nextLine();
    }

    private static void limpiarPantallaVisual() {
        System.out.println("\n\n");
    }

    private static class Fraccion {
        private final BigInteger numerador;
        private final BigInteger denominador;

        Fraccion(BigInteger numerador, BigInteger denominador) {
            if (denominador.equals(BigInteger.ZERO)) {
                throw new ArithmeticException("El denominador no puede ser cero.");
            }

            if (denominador.signum() < 0) {
                numerador = numerador.negate();
                denominador = denominador.negate();
            }

            BigInteger divisor = numerador.gcd(denominador);
            this.numerador = numerador.divide(divisor);
            this.denominador = denominador.divide(divisor);
        }

        static Fraccion desdeTexto(String texto) {
            String[] partes = texto.trim().split("/");

            if (partes.length != 2) {
                throw new IllegalArgumentException("Formato de fracción inválido.");
            }

            BigInteger numerador = new BigInteger(partes[0].trim());
            BigInteger denominador = new BigInteger(partes[1].trim());

            return new Fraccion(numerador, denominador);
        }

        static Fraccion desdeDouble(double valor) {
            BigDecimal decimal = BigDecimal.valueOf(valor);
            BigInteger numerador = decimal.unscaledValue();
            BigInteger denominador = BigInteger.TEN.pow(decimal.scale());
            return new Fraccion(numerador, denominador);
        }

        Fraccion sumar(Fraccion otra) {
            BigInteger nuevoNumerador = this.numerador.multiply(otra.denominador)
                    .add(otra.numerador.multiply(this.denominador));
            BigInteger nuevoDenominador = this.denominador.multiply(otra.denominador);
            return new Fraccion(nuevoNumerador, nuevoDenominador);
        }

        Fraccion negativo() {
            return new Fraccion(this.numerador.negate(), this.denominador);
        }

        Fraccion valorAbsoluto() {
            return new Fraccion(this.numerador.abs(), this.denominador);
        }

        @Override
        public String toString() {
            if (denominador.equals(BigInteger.ONE)) {
                return numerador.toString();
            }

            return numerador + "/" + denominador;
        }
    }

    private static class Pregunta {
        private final String texto;
        private final String[] opciones;
        private final String respuestaCorrecta;

        Pregunta(String texto, String[] opciones, String respuestaCorrecta) {
            this.texto = texto;
            this.opciones = opciones;
            this.respuestaCorrecta = respuestaCorrecta;
        }
    }
}
