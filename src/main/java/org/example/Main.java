package org.example;

import Objetos.CuentaCripto;
import Objetos.Cajero;
import Objetos.CajeroCallable;
import Objetos.CuentaCripto;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        Scanner entradaUsuario = new Scanner(System.in);

        System.out.println("=== SISTEMA DE CAJEROS AUTOMÁTICOS ===");
        System.out.print("Introduce tu nombre: ");
        String nombreUsuario = entradaUsuario.nextLine();

        // Crear cuenta con saldo inicial
        CuentaCripto cuentaPrincipal = new CuentaCripto(10000.0);
        System.out.println("\n--- Saldo inicial de la cuenta: " + cuentaPrincipal.getSaldo() + " ---\n");

        // 1. Ejecutar con Runnable usando Executors
        System.out.println("\n=== 1. Ejecutando 10 cajeros con Runnable (Executors) ===");
        ejecutarCajerosRunnable(cuentaPrincipal, nombreUsuario);
        System.out.println("Saldo después de Runnable: " + cuentaPrincipal.getSaldo() + "\n");

        // 2. Ejecutar con Callable usando CompletableFuture
        System.out.println("\n=== 2. Ejecutando 10 cajeros con Callable (CompletableFuture) ===");
        ejecutarCajerosCallable(cuentaPrincipal, nombreUsuario);
        System.out.println("Saldo después de Callable: " + cuentaPrincipal.getSaldo() + "\n");

        // 3. Demostración con Thread sin executors
        System.out.println("\n=== 3. Demostración con Thread (sin executors) ===");
        ejecutarCajerosConThread(cuentaPrincipal, nombreUsuario);
        System.out.println("Saldo después de Thread: " + cuentaPrincipal.getSaldo() + "\n");

        // Resumen final
        System.out.println("\n==========================================");
        System.out.println("RESUMEN FINAL");
        System.out.println("==========================================");
        System.out.println("Saldo inicial: 10000.0");
        System.out.println("Saldo final: " + cuentaPrincipal.getSaldo());
        System.out.println("Diferencia: " + (cuentaPrincipal.getSaldo() - 10000.0));
        System.out.println("==========================================");

        entradaUsuario.close();
    }

    public static void ejecutarCajerosCallable(CuentaCripto cuentaPrincipal, String nombreUsuario) {
        ExecutorService poolDeHilos = Executors.newFixedThreadPool(10);
        List<CompletableFuture<String>> listaResultados = new ArrayList<>();
        Queue<Integer> colaCantidades = obtenerNumerosDesdeXML(nombreUsuario);

        Callable<String> cajero1 = new CajeroCallable(cuentaPrincipal, "1", true, colaCantidades.poll());
        Callable<String> cajero2 = new CajeroCallable(cuentaPrincipal, "2", true, colaCantidades.poll());
        Callable<String> cajero3 = new CajeroCallable(cuentaPrincipal, "3", false, colaCantidades.poll());
        Callable<String> cajero4 = new CajeroCallable(cuentaPrincipal, "4", true, colaCantidades.poll());
        Callable<String> cajero5 = new CajeroCallable(cuentaPrincipal, "5", true, colaCantidades.poll());
        Callable<String> cajero6 = new CajeroCallable(cuentaPrincipal, "6", false, colaCantidades.poll());
        Callable<String> cajero7 = new CajeroCallable(cuentaPrincipal, "7", true, colaCantidades.poll());
        Callable<String> cajero8 = new CajeroCallable(cuentaPrincipal, "8", true, colaCantidades.poll());
        Callable<String> cajero9 = new CajeroCallable(cuentaPrincipal, "9", false, colaCantidades.poll());
        Callable<String> cajero10 = new CajeroCallable(cuentaPrincipal, "10", true, colaCantidades.poll());

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero1.call();
            } catch (Exception excepcion) {
                return "Error en cajero1: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero2.call();
            } catch (Exception excepcion) {
                return "Error en cajero2: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero3.call();
            } catch (Exception excepcion) {
                return "Error en cajero3: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero4.call();
            } catch (Exception excepcion) {
                return "Error en cajero4: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero5.call();
            } catch (Exception excepcion) {
                return "Error en cajero5: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero6.call();
            } catch (Exception excepcion) {
                return "Error en cajero6: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero7.call();
            } catch (Exception excepcion) {
                return "Error en cajero7: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero8.call();
            } catch (Exception excepcion) {
                return "Error en cajero8: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero9.call();
            } catch (Exception excepcion) {
                return "Error en cajero9: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        listaResultados.add(CompletableFuture.supplyAsync(() -> {
            try {
                return cajero10.call();
            } catch (Exception excepcion) {
                return "Error en cajero10: " + excepcion.getMessage();
            }
        }, poolDeHilos));

        // Esperar a que todos los CompletableFutures se completen
        CompletableFuture<Void> todasLasTareas = CompletableFuture.allOf(
                listaResultados.toArray(new CompletableFuture[0])
        );

        try {
            todasLasTareas.get(2, TimeUnit.MINUTES);
            System.out.println("Todos los hilos Callable terminaron correctamente");

            // Obtener y mostrar los resultados
            for (int indice = 0; indice < listaResultados.size(); indice++) {
                try {
                    System.out.println("Cajero " + (indice + 1) + ": " + listaResultados.get(indice).get());
                } catch (ExecutionException | InterruptedException excepcion) {
                    System.out.println("Error al obtener resultado: " + excepcion.getMessage());
                }
            }
        } catch (InterruptedException | ExecutionException | TimeoutException excepcion) {
            System.out.println("Error: " + excepcion.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            poolDeHilos.shutdown();
        }
    }

    public static void ejecutarCajerosRunnable(CuentaCripto cuentaPrincipal, String nombreUsuario) {
        ExecutorService poolDeHilos = Executors.newFixedThreadPool(10);
        Queue<Integer> colaCantidades = obtenerNumerosDesdeXML(nombreUsuario);

        Runnable cajero1 = new Cajero(cuentaPrincipal, "1", true, colaCantidades.poll());
        Runnable cajero2 = new Cajero(cuentaPrincipal, "2", true, colaCantidades.poll());
        Runnable cajero3 = new Cajero(cuentaPrincipal, "3", false, colaCantidades.poll());
        Runnable cajero4 = new Cajero(cuentaPrincipal, "4", true, colaCantidades.poll());
        Runnable cajero5 = new Cajero(cuentaPrincipal, "5", true, colaCantidades.poll());
        Runnable cajero6 = new Cajero(cuentaPrincipal, "6", false, colaCantidades.poll());
        Runnable cajero7 = new Cajero(cuentaPrincipal, "7", true, colaCantidades.poll());
        Runnable cajero8 = new Cajero(cuentaPrincipal, "8", true, colaCantidades.poll());
        Runnable cajero9 = new Cajero(cuentaPrincipal, "9", false, colaCantidades.poll());
        Runnable cajero10 = new Cajero(cuentaPrincipal, "10", true, colaCantidades.poll());

        poolDeHilos.submit(cajero1);
        poolDeHilos.submit(cajero2);
        poolDeHilos.submit(cajero3);
        poolDeHilos.submit(cajero4);
        poolDeHilos.submit(cajero5);
        poolDeHilos.submit(cajero6);
        poolDeHilos.submit(cajero7);
        poolDeHilos.submit(cajero8);
        poolDeHilos.submit(cajero9);
        poolDeHilos.submit(cajero10);

        poolDeHilos.shutdown();
        try {
            if (poolDeHilos.awaitTermination(2, TimeUnit.MINUTES)) {
                System.out.println("Todos los hilos Runnable terminaron correctamente");
            } else {
                System.out.println("Error: No todos los hilos han terminado");
            }
        } catch (InterruptedException excepcion) {
            System.out.println(excepcion.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    public static void ejecutarCajerosConThread(CuentaCripto cuentaPrincipal, String nombreUsuario) {
        System.out.println("\n=== Demostración con Thread (sin executors) ===");
        Queue<Integer> colaCantidades = obtenerNumerosDesdeXML(nombreUsuario);
        List<Thread> listaDeThreads = new ArrayList<>();

        // Crear 10 threads manualmente
        for (int numeroCajero = 1; numeroCajero <= 10; numeroCajero++) {
            boolean esOperacionDeRetiro = (numeroCajero % 3 != 0); // Alternamos entre retirar y depositar
            Integer cantidadDinero = colaCantidades.poll();
            if (cantidadDinero != null) {
                Runnable cajeroActual = new Cajero(cuentaPrincipal, String.valueOf(numeroCajero),
                        esOperacionDeRetiro, cantidadDinero);
                Thread hiloNuevo = new Thread(cajeroActual, "Thread-Cajero-" + numeroCajero);
                listaDeThreads.add(hiloNuevo);
            }
        }

        // Iniciar todos los threads
        for (Thread hiloActual : listaDeThreads) {
            hiloActual.start();
        }

        // Esperar a que todos terminen
        for (Thread hiloActual : listaDeThreads) {
            try {
                hiloActual.join();
            } catch (InterruptedException excepcion) {
                System.out.println("Error esperando al hilo: " + excepcion.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Todos los threads manuales terminaron correctamente");
    }

    public static Queue<Integer> obtenerNumerosDesdeXML(String nombreUsuario) {
        Queue<Integer> colaNumerica = new LinkedList<>();
        try {
            File archivoXML = new File("src/main/resources/numeros.xml");
            DocumentBuilderFactory fabricaDocumentos = DocumentBuilderFactory.newInstance();
            DocumentBuilder constructorDocumentos = fabricaDocumentos.newDocumentBuilder();
            Document documentoXML = constructorDocumentos.parse(archivoXML);

            // Normalizar el documento
            documentoXML.getDocumentElement().normalize();

            // Determinar qué números cargar según la inicial del nombre
            char letraInicial = nombreUsuario.toUpperCase().charAt(0);
            String categoriaNumeros;

            if (letraInicial >= 'A' && letraInicial <= 'I') {
                categoriaNumeros = "fibonacci";
                System.out.println("Cargando números de Fibonacci (nombre empieza con " + letraInicial + ")");
            } else if (letraInicial >= 'J' && letraInicial <= 'Q') {
                categoriaNumeros = "primos";
                System.out.println("Cargando números primos (nombre empieza con " + letraInicial + ")");
            } else {
                categoriaNumeros = "aleatorios";
                System.out.println("Cargando números aleatorios (nombre empieza con " + letraInicial + ")");
            }

            // Obtener los números deseados
            NodeList listaNodosNumeros = documentoXML.getElementsByTagName(categoriaNumeros);
            if (listaNodosNumeros.getLength() > 0) {
                Element elementoNumeros = (Element) listaNodosNumeros.item(0);
                String contenidoTexto = elementoNumeros.getTextContent();
                String[] numerosEnTexto = contenidoTexto.split(",");
                for (String numeroTexto : numerosEnTexto) {
                    int valorNumerico = Integer.parseInt(numeroTexto.trim());
                    colaNumerica.add(valorNumerico);
                    System.out.println("Cargado el número: " + valorNumerico);
                }
            }

        } catch (ParserConfigurationException | SAXException | IOException excepcion) {
            excepcion.printStackTrace();
        }
        return colaNumerica;
    }
} // Fin main