package co.edu.poli.examen1.model;

/**
 * Clase abstracta que define el contrato para operaciones CRUD (Create, Read, Update, Delete)
 * sobre recetas. Proporciona la estructura base para implementaciones específicas
 * del sistema de gestión de recetas.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-10-28
 */
public abstract class OperacionCrud {
    
    /**
     * Crea una nueva receta en el sistema.
     * 
     * @param receta La receta a crear
     * @return true si la receta fue creada exitosamente, false en caso contrario
     * @throws RuntimeException si la receta es null o ya existe una receta con el mismo ID
     */
    public abstract boolean create(Receta receta);
    
    /**
     * Busca y retorna una receta por su ID.
     * 
     * @param id El ID de la receta a buscar
     * @return La receta encontrada o null si no existe
     * @throws RuntimeException si el ID es inválido (menor o igual a 0)
     */
    public abstract Receta read(int id);
    
    /**
     * Retorna todas las recetas almacenadas en el sistema.
     * 
     * @return Array con todas las recetas, array vacío si no hay recetas
     */
    public abstract Receta[] readAll();
    
    /**
     * Actualiza una receta existente en el sistema.
     * 
     * @param receta La receta con los datos actualizados
     * @return true si la actualización fue exitosa, false si la receta no existe
     * @throws RuntimeException si la receta es null
     */
    public abstract boolean update(Receta receta);
    
    /**
     * Elimina una receta del sistema por su ID.
     * 
     * @param id El ID de la receta a eliminar
     * @return true si la eliminación fue exitosa, false si la receta no existe
     * @throws RuntimeException si el ID es inválido (menor o igual a 0)
     */
    public abstract boolean delete(int id);
    
    /**
     * Busca recetas por categoría.
     * 
     * @param categoria La categoría a buscar
     * @return Array de recetas que coinciden con la categoría
     * @throws RuntimeException si la categoría es null o vacía
     */
    public abstract Receta[] findByCategoria(String categoria);
    
    /**
     * Busca recetas por nombre del autor.
     * 
     * @param nombreAutor El nombre del autor a buscar
     * @return Array de recetas del autor especificado
     * @throws RuntimeException si el nombre del autor es null o vacío
     */
    public abstract Receta[] findByAutor(String nombreAutor);
    
    /**
     * Retorna el número total de recetas en el sistema.
     * 
     * @return Cantidad total de recetas almacenadas
     */
    public abstract int count();
}