package co.edu.poli.examen1.model;

/**
 * Representa un comentario realizado sobre una receta.
 * Contiene información del autor del comentario, la fecha en que fue creado
 * y una calificación otorgada.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class comentario {
    /** Identificador único del comentario */
    private String id;
    /** Nombre del autor del comentario */
    private String autor;
    /** Fecha en la que se realizó el comentario (formato: AAAA-MM-DD) */
    private String fecha;
    /** Calificación numérica otorgada en el comentario */
    private double calificacion;

    /**
     * Constructor completo que inicializa todos los atributos de un comentario.
     * 
     * @param id Identificador único del comentario
     * @param autor Nombre del autor del comentario
     * @param fecha Fecha en la que se realizó el comentario
     * @param calificacion Calificación numérica otorgada
     */
    public comentario(String id, String autor, String fecha, double calificacion) {
        this.id = id;
        this.autor = autor;
        this.fecha = fecha;
        this.calificacion = calificacion;
    }

    /**
     * Constructor alternativo que permite crear un comentario sin especificar la fecha.
     * La fecha se asigna por defecto como "2025-09-11".
     * 
     * @param id Identificador único del comentario
     * @param autor Nombre del autor del comentario
     * @param calificacion Calificación numérica otorgada
     */
    public comentario(String id, String autor, double calificacion) {
        this(id, autor, "2025-09-11", calificacion); // Fecha por defecto
    }

    /**
     * Devuelve una representación en texto del comentario.
     * 
     * @return Cadena con el id, autor, fecha y calificación
     */
    @Override
    public String toString() {
        return "Comentario{" +
                "id='" + id + '\'' +
                ", autor='" + autor + '\'' +
                ", fecha='" + fecha + '\'' +
                ", calificacion=" + calificacion +
                '}';
    }
}
