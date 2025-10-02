package co.edu.poli.examen1.model;

/**
 * Representa la relación entre una receta y un ingrediente específico.
 * Contiene el ingrediente, la cantidad necesaria y la unidad de medida.
 * 
 * Ejemplo: 200 gramos de harina, 1 taza de leche, 2 cucharadas de azúcar.
 * 
 * Esta clase se utiliza como parte de la composición de una receta.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class RecetaIngrediente {
    /** Ingrediente utilizado en la receta */
    private Ingrediente ingrediente;
    /** Cantidad del ingrediente requerida */
    private double cantidad;
    /** Unidad de medida (ejemplo: gramos, tazas, cucharadas) */
    private String unidad;

    /**
     * Constructor que inicializa un ingrediente dentro de una receta.
     * 
     * @param ingrediente Objeto de tipo Ingrediente
     * @param cantidad Cantidad del ingrediente requerida
     * @param unidad Unidad de medida (ejemplo: gramos, tazas, ml)
     */
    public RecetaIngrediente(Ingrediente ingrediente, double cantidad, String unidad) {
        this.ingrediente = ingrediente;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    /**
     * Obtiene el ingrediente de la receta.
     * 
     * @return Ingrediente
     */
    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    /**
     * Establece un nuevo ingrediente para la receta.
     * 
     * @param ingrediente Objeto de tipo Ingrediente
     */
    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    /**
     * Obtiene la cantidad requerida del ingrediente.
     * 
     * @return Cantidad del ingrediente
     */
    public double getCantidad() {
        return cantidad;
    }

    /**
     * Establece una nueva cantidad para el ingrediente.
     * 
     * @param cantidad Nueva cantidad requerida
     */
    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Obtiene la unidad de medida del ingrediente.
     * 
     * @return Unidad de medida (gramos, tazas, etc.)
     */
    public String getUnidad() {
        return unidad;
    }

    /**
     * Establece una nueva unidad de medida para el ingrediente.
     * 
     * @param unidad Nueva unidad de medida
     */
    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }
}
