package com.inventario.db;

public class ValidadorXML {
    
    /**
     * Valida la estructura básica de un producto XML
     * @param xmlContent Contenido XML como String
     * @return true si tiene la estructura básica correcta
     */
    public boolean validar(String xmlContent) {
        try {
            // Validación básica: verificar que contiene los elementos requeridos
            boolean tieneId = xmlContent.contains("<id>") && xmlContent.contains("</id>");
            boolean tieneNombre = xmlContent.contains("<nombre>") && xmlContent.contains("</nombre>");
            boolean tieneProveedor = xmlContent.contains("<proveedor>") && xmlContent.contains("</proveedor>");
            boolean tieneUnidades = xmlContent.contains("<unidades>") && xmlContent.contains("</unidades>");
            boolean tienePrecio = xmlContent.contains("<precio>") && xmlContent.contains("</precio>");
            boolean tieneProducto = xmlContent.contains("<producto>") && xmlContent.contains("</producto>");
            
            return tieneId && tieneNombre && tieneProveedor && tieneUnidades && tienePrecio && tieneProducto;
        } catch (Exception e) {
            System.err.println("Error de validación: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Valida y lanza excepción con detalles si falla
     * @param xmlContent Contenido XML como String
     * @throws Exception si la validación falla
     */
    public void validarConExcepcion(String xmlContent) throws Exception {
        if (!validar(xmlContent)) {
            throw new Exception("El documento XML no tiene la estructura correcta de producto");
        }
    }
}