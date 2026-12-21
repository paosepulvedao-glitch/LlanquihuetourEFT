package cl.duoc.llanquihuetour.data;



import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.util.RutInvalidoException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee los archivos .txt de la carpeta resources y los convierte en objetos del modelo.
 */


public class LectorArchivos {

    private static final String CARPETA = "resources/";



    // ---------- AUXILIARES ----------


    /** Esto lee un archivo y devuelve sus líneas, sin las vacías. */
    private List<String> leerLineas(String nombreArchivo) {
        List<String> lineas = new ArrayList<>();
        try {
            for (String linea : Files.readAllLines(Path.of(CARPETA + nombreArchivo), StandardCharsets.UTF_8)) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer " + nombreArchivo + ": " + e.getMessage());
        }
        return lineas;
    }



    // ---------- actividadTuristica.txt ----------


    public ArrayList<ActividadTuristica> cargarActividades() {
        ArrayList<ActividadTuristica> actividades = new ArrayList<>();
        for (String linea : leerLineas("actividadTuristica.txt")) {
            String[] p = linea.split(";");
            if (p.length != 2) {
                System.out.println("Actividad omitida (campos incorrectos): " + linea);
                continue;
            }
            actividades.add(new ActividadTuristica(p[0].trim(), p[1].trim()));
        }
        return actividades;
    }



    // ---------- clientes.txt ----------


    public ArrayList<Cliente> cargarClientes() {
        ArrayList<Cliente> clientes = new ArrayList<>();
        for (String linea : leerLineas("cliente.txt")) {
            try {
                String[] p = linea.split(";");
                if (p.length != 9) {
                    System.out.println("Cliente omitido (campos incorrectos): " + linea);
                    continue;
                }
                Rut rut = new Rut(p[1]);
                Direccion dir = new Direccion(p[3], p[4], p[5]);
                clientes.add(new Cliente(p[0], rut, Integer.parseInt(p[2].trim()), dir,
                        p[6], p[7], p[8]));
            } catch (RutInvalidoException e) {
                System.out.println("Cliente omitido (RUT inválido): " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Cliente omitido (edad no numérica): " + linea);
            }
        }
        return clientes;
    }



    // ---------- guia.txt ----------


    public ArrayList<Guia> cargarGuias() {
        ArrayList<Guia> guias = new ArrayList<>();
        for (String linea : leerLineas("guia.txt")) {
            try {
                String[] p = linea.split(";");
                if (p.length != 10) {
                    System.out.println("Guía omitido (campos incorrectos): " + linea);
                    continue;
                }
                Rut rut = new Rut(p[1]);
                Direccion dir = new Direccion(p[3], p[4], p[5]);
                guias.add(new Guia(p[0], rut, Integer.parseInt(p[2].trim()), dir,
                        p[6], p[7], p[8].trim(), p[9].trim()));
            } catch (RutInvalidoException e) {
                System.out.println("Guía omitido (RUT inválido): " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Guía omitido (edad no numérica): " + linea);
            }
        }
        return guias;
    }



    // ---------- proveedorServicios.txt ----------


    public ArrayList<ProveedorServicio> cargarProveedores() {
        ArrayList<ProveedorServicio> proveedores = new ArrayList<>();
        for (String linea : leerLineas("proveedorServicio.txt")) {
            try {
                String[] p = linea.split(";");
                if (p.length != 11) {
                    System.out.println("Proveedor omitido (campos incorrectos): " + linea);
                    continue;
                }
                Rut rut = new Rut(p[1]);
                Direccion dir = new Direccion(p[3], p[4], p[5]);
                proveedores.add(new ProveedorServicio(p[0], rut, Integer.parseInt(p[2].trim()), dir,
                        p[6], p[7], p[8], p[9].trim(), Double.parseDouble(p[10].trim())));
            } catch (RutInvalidoException e) {
                System.out.println("Proveedor omitido (RUT inválido): " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Proveedor omitido (edad o tarifa no numérica): " + linea);
            }
        }
        return proveedores;
    }



    // ---------- paqueteTuristico.txt ----------


    public ArrayList<PaqueteTuristico> cargarPaquetes(ArrayList<Guia> guias,
                                                      ArrayList<ActividadTuristica> actividades) {
        ArrayList<PaqueteTuristico> paquetes = new ArrayList<>();
        for (String linea : leerLineas("paqueteTuristico.txt")) {
            try {
                String[] p = linea.split(";");
                if (p.length != 6) {
                    System.out.println("Paquete omitido (campos incorrectos): " + linea);
                    continue;
                }

                Guia guiaEncontrado = null;
                for (Guia g : guias) {
                    if (g.getRut().toString().equals(p[5].trim())) {
                        guiaEncontrado = g;
                    }
                }
                if (guiaEncontrado == null) {
                    System.out.println("Paquete omitido (el guía no existe): " + linea);
                    continue;
                }

                PaqueteTuristico paquete = new PaqueteTuristico(p[0].trim(), p[1].trim(),
                        Double.parseDouble(p[2].trim()), Integer.parseInt(p[3].trim()),
                        Integer.parseInt(p[4].trim()), guiaEncontrado);

                // El itinerario del paquete: las actividades con el mismo nombre
                for (ActividadTuristica a : actividades) {
                    if (a.getNombre().equalsIgnoreCase(paquete.getNombre())) {
                        paquete.agregarActividad(a);
                    }
                }
                paquetes.add(paquete);

            } catch (NumberFormatException e) {
                System.out.println("Paquete omitido (precio, duración o cupos no numéricos): " + linea);
            }
        }
        return paquetes;
    }



    // ---------- reserva.txt ----------


    public ArrayList<Reserva> cargarReservas(ArrayList<Cliente> clientes,
                                             ArrayList<PaqueteTuristico> paquetes) {
        ArrayList<Reserva> reservas = new ArrayList<>();
        for (String linea : leerLineas("reserva.txt")) {
            try {
                String[] p = linea.split(";");
                if (p.length != 4) {
                    System.out.println("Reserva omitida (campos incorrectos): " + linea);
                    continue;
                }

                Cliente clienteEncontrado = null;
                for (Cliente c : clientes) {
                    if (c.getRut().toString().equals(p[0].trim())) {
                        clienteEncontrado = c;
                    }
                }

                PaqueteTuristico paqueteEncontrado = null;
                for (PaqueteTuristico pq : paquetes) {
                    if (pq.getNombre().equalsIgnoreCase(p[1].trim())) {
                        paqueteEncontrado = pq;
                    }
                }

                if (clienteEncontrado == null || paqueteEncontrado == null) {
                    System.out.println("Reserva omitida (cliente o paquete no existe): " + linea);
                    continue;
                }

                reservas.add(new Reserva(clienteEncontrado, paqueteEncontrado,
                        p[2].trim(), Integer.parseInt(p[3].trim())));

            } catch (NumberFormatException e) {
                System.out.println("Reserva omitida (cantidad no numérica): " + linea);
            }
        }
        return reservas;
    }
}