package com.inventario.db;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.client.XmlRpcClient;
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl;

import com.inventario.model.Producto;

public class ConexionExistDB {
    
    private XmlRpcClient client;
    private String usuario;
    private String password;
    private ValidadorXML validador;
    
    // Constructor
    public ConexionExistDB(String url, String usuario, String password) throws Exception {
        this.usuario = usuario;
        this.password = password;
        
        // Configurar cliente XML-RPC
        XmlRpcClientConfigImpl config = new XmlRpcClientConfigImpl();
        config.setServerURL(new URL(url));
        config.setBasicUserName(usuario);
        config.setBasicPassword(password);
        
        client = new XmlRpcClient();
        client.setConfig(config);
        
        // Inicializar validador
        validador = new ValidadorXML();
        
        System.out.println("Conexión establecida con eXist-db");
    }
    
    /**
     * Crear una colección en eXist-db
     */
    public boolean crearColeccion(String rutaColeccion) {
        try {
            Vector<Object> params = new Vector<>();
            params.add(rutaColeccion);
            
            client.execute("createCollection", params);
            System.out.println("Colección creada: " + rutaColeccion);
            return true;
        } catch (Exception e) {
            System.err.println("Error al crear colección: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar una colección de eXist-db
     */
    public boolean eliminarColeccion(String rutaColeccion) {
        try {
            Vector<Object> params = new Vector<>();
            params.add(rutaColeccion);
            
            client.execute("removeCollection", params);
            System.out.println("Colección eliminada: " + rutaColeccion);
            return true;
        } catch (Exception e) {
            System.err.println("Error al eliminar colección: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Listar colecciones disponibles
     */
    public List<String> listarColecciones(String rutaPadre) {
        List<String> colecciones = new ArrayList<>();
        try {
            // Usar XQuery para listar las colecciones hijas
            String xquery = "for $col in xmldb:get-child-collections('" + rutaPadre + "') return $col";
            
            // 1. Ejecutar la consulta
            Vector<Object> params = new Vector<>();
            params.add(xquery.getBytes("UTF-8"));
            params.add(new HashMap<String, Object>());
            
            Integer resultId = (Integer) client.execute("executeQuery", params);
            
            if (resultId != null && resultId > 0) {
                // 2. Obtener el número de resultados
                Vector<Object> params2 = new Vector<>();
                params2.add(resultId);
                Integer hits = (Integer) client.execute("getHits", params2);
                
                // 3. Recuperar cada resultado
                for (int i = 0; i < hits; i++) {
                    Vector<Object> params3 = new Vector<>();
                    params3.add(resultId);
                    params3.add(i);
                    params3.add(new HashMap<String, Object>());
                    
                    byte[] result = (byte[]) client.execute("retrieve", params3);
                    if (result != null) {
                        colecciones.add(new String(result, "UTF-8"));
                    }
                }
                
                // 4. Liberar recursos
                Vector<Object> params4 = new Vector<>();
                params4.add(resultId);
                client.execute("releaseQueryResult", params4);
            }
            
        } catch (Exception e) {
            System.err.println("Error al listar colecciones: " + e.getMessage());
        }
        return colecciones;
    }
    
    /**
     * Almacenar un producto en eXist-db
     */
    public boolean almacenarProducto(String coleccion, Producto producto) {
        try {
            String xmlContent = producto.toXML();
            
            // Validar el XML
            if (!validador.validar(xmlContent)) {
                System.err.println("El XML del producto no es válido");
                return false;
            }
            
            String nombreDocumento = "producto_" + producto.getId() + ".xml";
            String rutaCompleta = coleccion + "/" + nombreDocumento;
            
            Vector<Object> params = new Vector<>();
            params.add(xmlContent.getBytes("UTF-8"));
            params.add(rutaCompleta);
            params.add(1); // Sobrescribir si existe
            
            Boolean result = (Boolean) client.execute("parse", params);
            
            if (result) {
                System.out.println("Producto almacenado: " + rutaCompleta);
            }
            
            return result;
        } catch (Exception e) {
            System.err.println("Error al almacenar producto: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar un documento de eXist-db
     */
    public boolean eliminarDocumento(String coleccion, String idProducto) {
        try {
            String nombreDocumento = "producto_" + idProducto + ".xml";
            String rutaCompleta = coleccion + "/" + nombreDocumento;
            
            Vector<Object> params = new Vector<>();
            params.add(rutaCompleta);
            
            Boolean result = (Boolean) client.execute("remove", params);
            
            if (result) {
                System.out.println("Documento eliminado: " + rutaCompleta);
            }
            
            return result;
        } catch (Exception e) {
            System.err.println("Error al eliminar documento: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener un documento XML de eXist-db usando XQuery
     */
    public String obtenerDocumento(String coleccion, String idProducto) {
        try {
            String nombreDocumento = "producto_" + idProducto + ".xml";
            String rutaCompleta = coleccion + "/" + nombreDocumento;
            
            // Usar XQuery para obtener el documento
            String xquery = "doc('" + rutaCompleta + "')";
            
            // 1. Ejecutar la consulta
            Vector<Object> params = new Vector<>();
            params.add(xquery.getBytes("UTF-8"));
            params.add(new HashMap<String, Object>());
            
            Integer resultId = (Integer) client.execute("executeQuery", params);
            
            if (resultId != null && resultId > 0) {
                // 2. Obtener el número de resultados
                Vector<Object> params2 = new Vector<>();
                params2.add(resultId);
                Integer hits = (Integer) client.execute("getHits", params2);
                
                if (hits > 0) {
                    // 3. Recuperar el primer resultado
                    Vector<Object> params3 = new Vector<>();
                    params3.add(resultId);
                    params3.add(0); // Índice del resultado (0 = primero)
                    params3.add(new HashMap<String, Object>());
                    
                    byte[] result = (byte[]) client.execute("retrieve", params3);
                    
                    // 4. Liberar recursos
                    Vector<Object> params4 = new Vector<>();
                    params4.add(resultId);
                    client.execute("releaseQueryResult", params4);
                    
                    if (result != null) {
                        return new String(result, "UTF-8");
                    }
                }
            }
            return null;
        } catch (Exception e) {
            System.err.println("Error al obtener documento '" + idProducto + "': " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Listar documentos en una colección
     */
    public List<String> listarDocumentos(String coleccion) {
        List<String> documentos = new ArrayList<>();
        try {
            Vector<Object> params = new Vector<>();
            params.add(coleccion);
            
            // Usar getDocumentListing en lugar de getCollectionDesc
            Object[] result = (Object[]) client.execute("getDocumentListing", params);
            
            // Cada elemento es el nombre de un documento
            for (Object item : result) {
                if (item != null) {
                    documentos.add(item.toString());
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error al listar documentos: " + e.getMessage());
            e.printStackTrace();
        }
        return documentos;
    }
    /**
     * Extraer información básica de un XML de producto
     */
    public Producto parsearProductoXML(String xmlContent) {
        try {
            Producto producto = new Producto();
            
            // Extraer ID
            int idStart = xmlContent.indexOf("<id>") + 4;
            int idEnd = xmlContent.indexOf("</id>");
            if (idStart > 3 && idEnd > idStart) {
                producto.setId(xmlContent.substring(idStart, idEnd));
            }
            
            // Extraer Nombre
            int nombreStart = xmlContent.indexOf("<nombre>") + 8;
            int nombreEnd = xmlContent.indexOf("</nombre>");
            if (nombreStart > 7 && nombreEnd > nombreStart) {
                producto.setNombre(xmlContent.substring(nombreStart, nombreEnd));
            }
            
            // Extraer Proveedor
            int proveedorStart = xmlContent.indexOf("<proveedor>") + 11;
            int proveedorEnd = xmlContent.indexOf("</proveedor>");
            if (proveedorStart > 10 && proveedorEnd > proveedorStart) {
                producto.setProveedor(xmlContent.substring(proveedorStart, proveedorEnd));
            }
            
            // Extraer Unidades
            int unidadesStart = xmlContent.indexOf("<unidades>") + 10;
            int unidadesEnd = xmlContent.indexOf("</unidades>");
            if (unidadesStart > 9 && unidadesEnd > unidadesStart) {
                String unidadesStr = xmlContent.substring(unidadesStart, unidadesEnd);
                producto.setUnidades(Integer.parseInt(unidadesStr));
            }
            
            // Extraer Precio
            int precioStart = xmlContent.indexOf("<precio>") + 8;
            int precioEnd = xmlContent.indexOf("</precio>");
            if (precioStart > 7 && precioEnd > precioStart) {
                String precioStr = xmlContent.substring(precioStart, precioEnd);
                producto.setPrecio(Double.parseDouble(precioStr));
            }
            
            return producto;
        } catch (Exception e) {
            System.err.println("Error al parsear XML: " + e.getMessage());
            return null;
        }
    }
}