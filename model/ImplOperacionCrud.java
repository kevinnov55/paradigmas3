package co.edu.poli.examen1.model;

/**
 * Implementación concreta de la clase abstracta OperacionCrud.
 * Proporciona funcionalidad completa para operaciones CRUD sobre recetas
 * utilizando un array dinámico como estructura de almacenamiento.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-10-28
 */
public class ImplOperacionCrud extends OperacionCrud {
    
    /** Array dinámico para almacenar las recetas */
    private Receta[] recetas;
    /** Contador de recetas almacenadas */
    private int contador;
    /** Capacidad inicial del array */
    private static final int CAPACIDAD_INICIAL = 10;
    
    /**
     * Constructor que inicializa el array de recetas con capacidad inicial.
     */
    public ImplOperacionCrud() {
        this.recetas = new Receta[CAPACIDAD_INICIAL];
        this.contador = 0;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean create(Receta receta) {
        if (receta == null) {
            throw new RuntimeException("La receta no puede ser null");
        }
        
        // Verificar si ya existe una receta con el mismo ID
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getIdReceta() == receta.getIdReceta()) {
                throw new RuntimeException("Ya existe una receta con el ID: " + receta.getIdReceta());
            }
        }
        
        // Expandir array si es necesario
        if (contador >= recetas.length) {
            expandirArray();
        }
        
        recetas[contador] = receta;
        contador++;
        return true;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Receta read(int id) {
        if (id <= 0) {
            throw new RuntimeException("El ID debe ser mayor que 0");
        }
        
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getIdReceta() == id) {
                return recetas[i];
            }
        }
        return null;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Receta[] readAll() {
        Receta[] resultado = new Receta[contador];
        for (int i = 0; i < contador; i++) {
            resultado[i] = recetas[i];
        }
        return resultado;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean update(Receta receta) {
        if (receta == null) {
            throw new RuntimeException("La receta no puede ser null");
        }
        
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getIdReceta() == receta.getIdReceta()) {
                recetas[i] = receta;
                return true;
            }
        }
        return false;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(int id) {
        if (id <= 0) {
            throw new RuntimeException("El ID debe ser mayor que 0");
        }
        
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getIdReceta() == id) {
                // Mover elementos hacia la izquierda para llenar el hueco
                for (int j = i; j < contador - 1; j++) {
                    recetas[j] = recetas[j + 1];
                }
                recetas[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Receta[] findByCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new RuntimeException("La categoría no puede ser null o vacía");
        }
        
        // Contar coincidencias primero
        int coincidencias = 0;
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getCategoria().toLowerCase().contains(categoria.toLowerCase())) {
                coincidencias++;
            }
        }
        
        // Crear array del tamaño exacto
        Receta[] resultado = new Receta[coincidencias];
        int indice = 0;
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getCategoria().toLowerCase().contains(categoria.toLowerCase())) {
                resultado[indice] = recetas[i];
                indice++;
            }
        }
        
        return resultado;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Receta[] findByAutor(String nombreAutor) {
        if (nombreAutor == null || nombreAutor.trim().isEmpty()) {
            throw new RuntimeException("El nombre del autor no puede ser null o vacío");
        }
        
        // Contar coincidencias primero
        int coincidencias = 0;
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getAutor().getNombre().toLowerCase().contains(nombreAutor.toLowerCase())) {
                coincidencias++;
            }
        }
        
        // Crear array del tamaño exacto
        Receta[] resultado = new Receta[coincidencias];
        int indice = 0;
        for (int i = 0; i < contador; i++) {
            if (recetas[i] != null && recetas[i].getAutor().getNombre().toLowerCase().contains(nombreAutor.toLowerCase())) {
                resultado[indice] = recetas[i];
                indice++;
            }
        }
        
        return resultado;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public int count() {
        return contador;
    }
    
    /**
     * Expande la capacidad del array cuando se alcanza el límite.
     */
    private void expandirArray() {
        int nuevaCapacidad = recetas.length * 2;
        Receta[] nuevoArray = new Receta[nuevaCapacidad];
        
        for (int i = 0; i < recetas.length; i++) {
            nuevoArray[i] = recetas[i];
        }
        
        recetas = nuevoArray;
    }
}