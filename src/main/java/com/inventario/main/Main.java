package com.inventario.main;

import java.util.List;
import java.util.Scanner;

import com.inventario.db.ConexionExistDB;
import com.inventario.model.Producto;

public class Main {
    
    private static ConexionExistDB conexion;
    private static Scanner scanner;
    private static final String COLECCION_BASE = "/db/inventario";
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        try {
            // Conectar con eXist-db
            System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
            System.out.println("Conectando con eXist-db...");
            
            String url = "http://localhost:8080/exist/xmlrpc";
            String usuario = "admin";
            String password = "admin";
            
            conexion = new ConexionExistDB(url, usuario, password);
            
            // Crear colección base si no existe
            conexion.crearColeccion(COLECCION_BASE);
            
            // Mostrar menú
            mostrarMenu();
            
        } catch (Exception e) {
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }
    
    private static void mostrarMenu() {
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n========================================");
            System.out.println("           MENÚ PRINCIPAL");
            System.out.println("========================================");
            System.out.println("1. Crear colección");
            System.out.println("2. Eliminar colección");
            System.out.println("3. Listar colecciones");
            System.out.println("4. Añadir producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Listar productos");
            System.out.println("7. Ver producto");
            System.out.println("8. Añadir productos de ejemplo");
            System.out.println("0. Salir");
            System.out.println("========================================");
            System.out.print("Seleccione una opción: ");
            
            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        crearColeccion();
                        break;
                    case 2:
                        eliminarColeccion();
                        break;
                    case 3:
                        listarColecciones();
                        break;
                    case 4:
                        anadirProducto();
                        break;
                    case 5:
                        eliminarProducto();
                        break;
                    case 6:
                        listarProductos();
                        break;
                    case 7:
                        verProducto();
                        break;
                    case 8:
                        anadirProductosEjemplo();
                        break;
                    case 0:
                        System.out.println("\n¡Hasta pronto!");
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduzca un número válido");
            }
        }
    }
    
    private static void crearColeccion() {
        System.out.print("\nNombre de la nueva colección: ");
        String nombre = scanner.nextLine();
        String rutaCompleta = COLECCION_BASE + "/" + nombre;
        
        if (conexion.crearColeccion(rutaCompleta)) {
            System.out.println("✓ Colección creada exitosamente");
        } else {
            System.out.println("✗ Error al crear la colección");
        }
    }
    
    private static void eliminarColeccion() {
        System.out.print("\nNombre de la colección a eliminar: ");
        String nombre = scanner.nextLine();
        String rutaCompleta = COLECCION_BASE + "/" + nombre;
        
        System.out.print("¿Está seguro? (S/N): ");
        String confirmacion = scanner.nextLine();
        
        if (confirmacion.equalsIgnoreCase("S")) {
            if (conexion.eliminarColeccion(rutaCompleta)) {
                System.out.println("✓ Colección eliminada exitosamente");
            } else {
                System.out.println("✗ Error al eliminar la colección");
            }
        } else {
            System.out.println("Operación cancelada");
        }
    }
    
    private static void listarColecciones() {
        System.out.println("\n--- COLECCIONES DISPONIBLES ---");
        List<String> colecciones = conexion.listarColecciones(COLECCION_BASE);
        
        if (colecciones.isEmpty()) {
            System.out.println("No hay colecciones disponibles");
        } else {
            for (String col : colecciones) {
                System.out.println("  • " + col);
            }
        }
    }
    
    private static void anadirProducto() {
        System.out.println("\n--- AÑADIR PRODUCTO ---");
        
        System.out.print("ID del producto: ");
        String id = scanner.nextLine();
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Proveedor: ");
        String proveedor = scanner.nextLine();
        
        System.out.print("Unidades: ");
        int unidades = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Precio: ");
        double precio = Double.parseDouble(scanner.nextLine());
        
        Producto producto = new Producto(id, nombre, proveedor, unidades, precio);
        
        if (conexion.almacenarProducto(COLECCION_BASE, producto)) {
            System.out.println("✓ Producto añadido exitosamente");
        } else {
            System.out.println("✗ Error al añadir el producto");
        }
    }
    
    private static void eliminarProducto() {
        System.out.print("\nID del producto a eliminar: ");
        String id = scanner.nextLine();
        
        System.out.print("¿Está seguro? (S/N): ");
        String confirmacion = scanner.nextLine();
        
        if (confirmacion.equalsIgnoreCase("S")) {
            if (conexion.eliminarDocumento(COLECCION_BASE, id)) {
                System.out.println("✓ Producto eliminado exitosamente");
            } else {
                System.out.println("✗ Error al eliminar el producto");
            }
        } else {
            System.out.println("Operación cancelada");
        }
    }
    
    private static void listarProductos() {
        System.out.println("\n--- PRODUCTOS EN INVENTARIO ---");
        List<String> documentos = conexion.listarDocumentos(COLECCION_BASE);
        
        if (documentos.isEmpty()) {
            System.out.println("No hay productos en el inventario");
        } else {
            System.out.println(String.format("%-10s %-35s %-20s %10s %12s", 
                "ID", "NOMBRE", "PROVEEDOR", "UNIDADES", "PRECIO"));
            System.out.println("─".repeat(90));
            
            for (String doc : documentos) {
                // Extraer el ID del nombre del documento
                String id = doc.replace("producto_", "").replace(".xml", "");
                
                // Obtener el documento completo
                String xml = conexion.obtenerDocumento(COLECCION_BASE, id);
                
                if (xml != null) {
                    Producto p = conexion.parsearProductoXML(xml);
                    if (p != null) {
                        System.out.println(String.format("%-10s %-35s %-20s %10d %12.2f€", 
                            p.getId(), 
                            p.getNombre(), 
                            p.getProveedor(), 
                            p.getUnidades(), 
                            p.getPrecio()));
                    }
                }
            }
        }
    }
    
    private static void verProducto() {
        System.out.print("\nID del producto: ");
        String id = scanner.nextLine();
        
        String xml = conexion.obtenerDocumento(COLECCION_BASE, id);
        
        if (xml != null) {
            System.out.println("\n--- CONTENIDO DEL PRODUCTO ---");
            System.out.println(xml);
        } else {
            System.out.println("✗ Producto no encontrado");
        }
    }
    
    private static void anadirProductosEjemplo() {
        System.out.println("\n--- AÑADIENDO PRODUCTOS DE EJEMPLO ---");
        
        Producto p1 = new Producto("P001", "Laptop Dell XPS 15", "Dell Inc", 25, 1299.99);
        Producto p2 = new Producto("P002", "Mouse Logitech MX Master", "Logitech", 150, 99.99);
        Producto p3 = new Producto("P003", "Teclado Mecánico Corsair K70", "Corsair", 80, 159.99);
        Producto p4 = new Producto("P004", "Monitor LG UltraWide 34", "LG Electronics", 40, 599.99);
        Producto p5 = new Producto("P005", "Webcam Logitech C920", "Logitech", 200, 79.99);
        
        int exitosos = 0;
        
        if (conexion.almacenarProducto(COLECCION_BASE, p1)) exitosos++;
        if (conexion.almacenarProducto(COLECCION_BASE, p2)) exitosos++;
        if (conexion.almacenarProducto(COLECCION_BASE, p3)) exitosos++;
        if (conexion.almacenarProducto(COLECCION_BASE, p4)) exitosos++;
        if (conexion.almacenarProducto(COLECCION_BASE, p5)) exitosos++;
        
        System.out.println("\n✓ " + exitosos + " productos de ejemplo añadidos correctamente");
    }
}