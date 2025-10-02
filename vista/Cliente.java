package co.edu.poli.examen1.vista;

import javax.swing.JOptionPane;
import co.edu.poli.examen1.model.*;

public class Cliente {
    
    public static void main(String[] args) {
        OperacionCrud servicio = new ImplOperacionCrud();
        
        JOptionPane.showMessageDialog(null, 
            "<html><body style='text-align: center; font-family: Arial; width: 300px;'>" +
            "<h2 style='color: #2E8B57;'>Sistema de Recetas</h2>" +
            "<p style='color: #4169E1; font-size: 14px;'>¡Bienvenido al mejor gestor de recetas!</p>" +
            "<p style='color: #FF6347;'>Organiza, busca y compara tus recetas favoritas</p>" +
            "</body></html>", 
            "Sistema de Recetas", JOptionPane.INFORMATION_MESSAGE);
        crearRecetasEjemplo(servicio);
        JOptionPane.showMessageDialog(null, 
            "<html><body style='text-align: center; font-family: Arial;'>" +
            "<h3 style='color: #32CD32;'>Inicialización Completa</h3>" +
            "<p style='color: #4169E1;'>Se han creado <b>2 recetas de ejemplo</b></p>" +
            "<p style='color: #FF8C00;'>Bizcocho tradicional (ID: 1)</p>" +
            "<p style='color: #FF8C00;'>Brownie saludable (ID: 2)</p>" +
            "</body></html>", 
            "Inicialización", JOptionPane.INFORMATION_MESSAGE);
        
        int opcion;
        do {
            opcion = mostrarMenu();
            
            switch (opcion) {
                case 1:
                    ejecutarCreate(servicio);
                    break;
                case 2:
                    ejecutarRead(servicio);
                    break;
                case 3:
                    ejecutarReadAll(servicio);
                    break;
                case 4:
                    ejecutarUpdate(servicio);
                    break;
                case 5:
                    ejecutarDelete(servicio);
                    break;
                case 6:
                    ejecutarConsultar(servicio);
                    break;
                case 7:
                    ejecutarComparar(servicio);
                    break;
                case 8:
                    JOptionPane.showMessageDialog(null, 
                        "<html><body style='text-align: center; font-family: Arial;'>" +
                        "<h2 style='color: #2E8B57;'>¡Hasta Luego!</h2>" +
                        "<p style='color: #4169E1;'>Gracias por usar el Sistema de Recetas</p>" +
                        "<p style='color: #FF6347;'>¡Que disfrutes cocinando!</p>" +
                        "</body></html>", 
                        "Despedida", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida.", 
                                                "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } while (opcion != 8);
    }
    
    public static int mostrarMenu() {
        String[] opciones = {
            "Crear nueva receta",
            "Consultar receta por ID", 
            "Mostrar todas las recetas",
            "Actualizar receta existente",
            "Eliminar receta",
            "Consultar informacion especifica",
            "Comparar dos recetas",
            "Salir del sistema"
        };
        
        int seleccion = JOptionPane.showOptionDialog(
            null,
            "Seleccione una opcion:",
            "Sistema de Gestion de Recetas",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        
        return seleccion + 1; 
    }
    
    public static void ejecutarCreate(OperacionCrud servicio) {
        try {
            Receta nuevaReceta = capturarRecetaUsuario();
            if (nuevaReceta != null) {
                boolean creada = servicio.create(nuevaReceta);
                
                if (creada) {
                    JOptionPane.showMessageDialog(null, 
                        "<html><body style='text-align: center;'>" +
                        "<h3 style='color: #32CD32;'>¡Éxito!</h3>" +
                        "<p style='color: #2E8B57;'>Receta creada exitosamente</p>" +
                        "</body></html>", 
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    mostrarDatosReceta(nuevaReceta);
                } else {
                    JOptionPane.showMessageDialog(null, 
                        "<html><body style='color: red; text-align: center;'>" +
                        "<h3>Error</h3>" +
                        "<p>No se pudo crear la receta</p>" +
                        "</body></html>", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void ejecutarRead(OperacionCrud servicio) {
        try {
            String input = JOptionPane.showInputDialog(null, "Ingrese el ID de la receta:", 
                                                     "Consultar Receta", JOptionPane.QUESTION_MESSAGE);
            
            if (input != null && !input.trim().isEmpty()) {
                int id = Integer.parseInt(input.trim());
                Receta receta = servicio.read(id);
                
                if (receta != null) {
                    JOptionPane.showMessageDialog(null, "Receta encontrada", 
                                                "Resultado", JOptionPane.INFORMATION_MESSAGE);
                    mostrarDatosReceta(receta);
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontro receta con ID: " + id, 
                                                "No Encontrado", JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID debe ser un numero valido", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void ejecutarReadAll(OperacionCrud servicio) {
        try {
            Receta[] recetas = servicio.readAll();
            if (recetas.length == 0) {
                JOptionPane.showMessageDialog(null, 
                    "<html><body style='text-align: center; font-size: 14px;'>" +
                    "<h2 style='color: #FF6347;'>Sistema Vacío</h2>" +
                    "<p>No hay recetas registradas en el sistema.</p>" +
                    "<p style='color: #4169E1;'>¡Crea tu primera receta!</p>" +
                    "</body></html>", 
                    "Sin Recetas", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder html = new StringBuilder();
                html.append("<html><body style='font-family: Arial; width: 500px;'>");
                html.append("<h2 style='color: #2E8B57; text-align: center;'>TODAS LAS RECETAS</h2>");
                html.append("<div style='background-color: #F0F8FF; padding: 8px; border-radius: 5px; text-align: center; margin-bottom: 15px;'>");
                html.append("<b style='color: #4169E1;'>Total de recetas: ").append(recetas.length).append("</b>");
                html.append("</div>");
                
                for (int i = 0; i < recetas.length; i++) {
                    if (recetas[i] != null) {
                        Receta r = recetas[i];
                        
                        String bgColor = (i % 2 == 0) ? "#F9F9F9" : "#FFFFFF";
                        
                        html.append("<div style='background-color: ").append(bgColor).append("; border: 2px solid #87CEEB; border-radius: 8px; padding: 10px; margin-bottom: 10px;'>");
                        html.append("<h3 style='color: #2E8B57; margin-top: 0;'>Receta #").append(i + 1).append("</h3>");
                        html.append("<ul style='list-style-type: none; padding-left: 0; margin: 5px 0;'>");
                        html.append("<li><b>ID:</b> ").append(r.getIdReceta()).append("</li>");
                        html.append("<li><b>Descripción:</b> <span style='color: #2E8B57;'>").append(r.getDescripcion()).append("</span></li>");
                        html.append("<li><b>Autor:</b> ").append(r.getAutor().getNombre()).append("</li>");
                        html.append("<li><b>Categoría:</b> <span style='color: #FF6347;'>").append(r.getCategoria()).append("</span></li>");
                        html.append("<li><b>Calificación:</b> ").append(r.getCalificacion()).append("/5.0</li>");
                        
                        int tiempoTotal = r.getTiempoPreparacion() + r.getTiempoCoccion();
                        html.append("<li><b>Tiempo Total:</b> <span style='color: #FF8C00;'>").append(tiempoTotal).append(" min</span></li>");
                        
                        html.append("</ul></div>");
                    }
                }
                
                html.append("</body></html>");
                
                JOptionPane.showMessageDialog(null, html.toString(), 
                                            "Todas las Recetas", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "<html><body style='color: red; font-size: 12px;'><b>Error:</b> " + e.getMessage() + "</body></html>", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void ejecutarUpdate(OperacionCrud servicio) {
        try {
            String input = JOptionPane.showInputDialog(null, "ID de la receta a actualizar:", 
                                                     "Actualizar Receta", JOptionPane.QUESTION_MESSAGE);
            
            if (input != null && !input.trim().isEmpty()) {
                int id = Integer.parseInt(input.trim());
                Receta existente = servicio.read(id);
                
                if (existente == null) {
                    JOptionPane.showMessageDialog(null, "No se encontro receta con ID: " + id, 
                                                "No Encontrado", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                JOptionPane.showMessageDialog(null, "Receta actual encontrada", 
                                            "Encontrado", JOptionPane.INFORMATION_MESSAGE);
                mostrarDatosReceta(existente);
                
                Receta actualizada = capturarRecetaUsuario();
                if (actualizada != null) {
                    boolean resultado = servicio.update(actualizada);
                    if (resultado) {
                        JOptionPane.showMessageDialog(null, 
                            "<html><body style='text-align: center;'>" +
                            "<h3 style='color: #32CD32;'>Receta Actualizada</h3>" +
                            "<p style='color: #2E8B57;'>La receta ha sido actualizada exitosamente</p>" +
                            "<p style='color: #4169E1;'>Todos los cambios han sido guardados</p>" +
                            "</body></html>", 
                            "Receta Actualizada", JOptionPane.INFORMATION_MESSAGE);
                        mostrarDatosReceta(actualizada);
                    } else {
                        JOptionPane.showMessageDialog(null, 
                            "<html><body style='text-align: center;'>" +
                            "<h3 style='color: #DC143C;'>Error</h3>" +
                            "<p style='color: #B22222;'>No se pudo actualizar la receta</p>" +
                            "<p style='color: #4169E1;'>Por favor, verifica los datos e inténtalo nuevamente</p>" +
                            "</body></html>", 
                            "Error de Actualización", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID debe ser un numero valido", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void ejecutarDelete(OperacionCrud servicio) {
        try {
            String input = JOptionPane.showInputDialog(null, "ID de la receta a eliminar:", 
                                                     "Eliminar Receta", JOptionPane.QUESTION_MESSAGE);
            
            if (input != null && !input.trim().isEmpty()) {
                int id = Integer.parseInt(input.trim());
                Receta receta = servicio.read(id);
                
                if (receta == null) {
                    JOptionPane.showMessageDialog(null, "No se encontro receta con ID: " + id, 
                                                "No Encontrado", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                JOptionPane.showMessageDialog(null, "Receta a eliminar encontrada", 
                                            "Encontrado", JOptionPane.INFORMATION_MESSAGE);
                mostrarDatosReceta(receta);
                
                int confirmacion = JOptionPane.showConfirmDialog(null, 
                    "¿Confirma la eliminacion de esta receta?", 
                    "Confirmar Eliminacion", 
                    JOptionPane.YES_NO_OPTION, 
                    JOptionPane.QUESTION_MESSAGE);
                
                if (confirmacion == JOptionPane.YES_OPTION) {
                    boolean eliminada = servicio.delete(id);
                    if (eliminada) {
                        JOptionPane.showMessageDialog(null, 
                            "<html><body style='text-align: center;'>" +
                            "<h3 style='color: #FF6347;'>Receta Eliminada</h3>" +
                            "<p style='color: #B22222;'>La receta ha sido eliminada exitosamente</p>" +
                            "<p style='color: #4169E1;'>La receta ya no está disponible en el sistema</p>" +
                            "</body></html>", 
                            "Receta Eliminada", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, 
                            "<html><body style='text-align: center;'>" +
                            "<h3 style='color: #DC143C;'>Error</h3>" +
                            "<p style='color: #B22222;'>No se pudo eliminar la receta</p>" +
                            "<p style='color: #4169E1;'>Verifica que la receta exista e inténtalo nuevamente</p>" +
                            "</body></html>", 
                            "Error de Eliminación", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Operacion cancelada.", 
                                                "Cancelado", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID debe ser un numero valido", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void ejecutarConsultar(OperacionCrud servicio) {
        String[] opciones = {"Por autor", "Por categoria"};
        
        int tipo = JOptionPane.showOptionDialog(
            null,
            "Seleccione tipo de consulta:",
            "Consulta Especifica",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        
        if (tipo == -1) return; 
        
        try {
            switch (tipo) {
                case 0: 
                    String autor = JOptionPane.showInputDialog(null, "Nombre del autor:", 
                                                             "Buscar por Autor", JOptionPane.QUESTION_MESSAGE);
                    
                    if (autor != null && !autor.trim().isEmpty()) {
                        Receta[] recetasAutor = servicio.findByAutor(autor.trim());
                        
                        if (recetasAutor.length == 0) {
                            JOptionPane.showMessageDialog(null, 
                                "<html><body style='text-align: center;'>" +
                                "<h3 style='color: #FF6347;'>Sin Resultados</h3>" +
                                "<p>No se encontraron recetas de <b>'" + autor + "'</b></p>" +
                                "<p style='color: #4169E1;'>Intenta con otro autor</p>" +
                                "</body></html>", 
                                "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            StringBuilder html = new StringBuilder();
                            html.append("<html><body style='font-family: Arial; width: 400px;'>");
                            html.append("<h2 style='color: #2E8B57; text-align: center;'>Recetas de '").append(autor).append("'</h2>");
                            html.append("<div style='background-color: #F0F8FF; padding: 8px; border-radius: 5px; text-align: center; margin-bottom: 15px;'>");
                            html.append("<b style='color: #4169E1;'>Encontradas: ").append(recetasAutor.length).append(" recetas</b>");
                            html.append("</div>");
                            
                            html.append("<ol style='padding-left: 20px;'>");
                            for (Receta r : recetasAutor) {
                                html.append("<li style='margin-bottom: 8px;'>");
                                html.append("<b style='color: #2E8B57;'>").append(r.getDescripcion()).append("</b>");
                                html.append("<br><span style='color: #666;'>ID: ").append(r.getIdReceta()).append("</span>");
                                html.append("<br><span style='color: #FF6347;'>").append(r.getCategoria()).append("</span>");
                                html.append("<br>Calificación: ").append(r.getCalificacion()).append("/5.0");
                                html.append("</li>");
                            }
                            html.append("</ol></body></html>");
                            
                            JOptionPane.showMessageDialog(null, html.toString(), 
                                                        "Recetas Encontradas", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                    break;    
                case 1:
                    String categoria = JOptionPane.showInputDialog(null, "Categoria:", 
                                                                 "Buscar por Categoria", JOptionPane.QUESTION_MESSAGE);
                    
                    if (categoria != null && !categoria.trim().isEmpty()) {
                        Receta[] recetasCategoria = servicio.findByCategoria(categoria.trim());
                        
                        if (recetasCategoria.length == 0) {
                            JOptionPane.showMessageDialog(null, 
                                "<html><body style='text-align: center;'>" +
                                "<h3 style='color: #FF6347;'>Sin Resultados</h3>" +
                                "<p>No se encontraron recetas en la categoría <b>'" + categoria + "'</b></p>" +
                                "<p style='color: #4169E1;'>Intenta con otra categoría</p>" +
                                "</body></html>", 
                                "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            StringBuilder html = new StringBuilder();
                            html.append("<html><body style='font-family: Arial; width: 400px;'>");
                            html.append("<h2 style='color: #2E8B57; text-align: center;'>Categoría '").append(categoria).append("'</h2>");
                            html.append("<div style='background-color: #F0F8FF; padding: 8px; border-radius: 5px; text-align: center; margin-bottom: 15px;'>");
                            html.append("<b style='color: #4169E1;'>Encontradas: ").append(recetasCategoria.length).append(" recetas</b>");
                            html.append("</div>");
                            
                            html.append("<ol style='padding-left: 20px;'>");
                            for (Receta r : recetasCategoria) {
                                html.append("<li style='margin-bottom: 8px;'>");
                                html.append("<b style='color: #2E8B57;'>").append(r.getDescripcion()).append("</b>");
                                html.append("<br><span style='color: #666;'>ID: ").append(r.getIdReceta()).append("</span>");
                                html.append("<br><span style='color: #9370DB;'>").append(r.getAutor().getNombre()).append("</span>");
                                html.append("<br>Calificación: ").append(r.getCalificacion()).append("/5.0");
                                html.append("</li>");
                            }
                            html.append("</ol></body></html>");
                            
                            JOptionPane.showMessageDialog(null, html.toString(), 
                                                        "Recetas Encontradas", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                    break;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void ejecutarComparar(OperacionCrud servicio) {
        try {
            String input1 = JOptionPane.showInputDialog(null, "ID de la primera receta:", 
                                                      "Comparar Recetas", JOptionPane.QUESTION_MESSAGE);
            
            if (input1 == null || input1.trim().isEmpty()) return;
            
            String input2 = JOptionPane.showInputDialog(null, "ID de la segunda receta:", 
                                                      "Comparar Recetas", JOptionPane.QUESTION_MESSAGE);
            
            if (input2 == null || input2.trim().isEmpty()) return;
            
            int id1 = Integer.parseInt(input1.trim());
            int id2 = Integer.parseInt(input2.trim());
            
            Receta r1 = servicio.read(id1);
            Receta r2 = servicio.read(id2);
            
            if (r1 == null) {
                JOptionPane.showMessageDialog(null, "Receta " + id1 + " no encontrada.", 
                                            "No Encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (r2 == null) {
                JOptionPane.showMessageDialog(null, "Receta " + id2 + " no encontrada.", 
                                            "No Encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            StringBuilder html = new StringBuilder();
            html.append("<html><body style='font-family: Arial; width: 500px;'>");
            html.append("<h2 style='color: #2E8B57; text-align: center;'>COMPARACIÓN DE RECETAS</h2>");
            
            // Receta 1
            html.append("<div style='background-color: #E6F3FF; border: 2px solid #4169E1; border-radius: 8px; padding: 10px; margin-bottom: 15px;'>");
            html.append("<h3 style='color: #4169E1; margin-top: 0;'>RECETA 1</h3>");
            html.append("<ul style='list-style-type: none; padding-left: 0;'>");
            html.append("<li><b>ID:</b> ").append(r1.getIdReceta()).append("</li>");
            html.append("<li><b>Descripción:</b> <span style='color: #2E8B57;'>").append(r1.getDescripcion()).append("</span></li>");
            html.append("<li><b>Autor:</b> ").append(r1.getAutor().getNombre()).append("</li>");
            html.append("<li><b>Categoría:</b> <span style='color: #FF6347;'>").append(r1.getCategoria()).append("</span></li>");
            html.append("</ul></div>");
            
            // Receta 2
            html.append("<div style='background-color: #F0FFE6; border: 2px solid #32CD32; border-radius: 8px; padding: 10px; margin-bottom: 15px;'>");
            html.append("<h3 style='color: #32CD32; margin-top: 0;'>RECETA 2</h3>");
            html.append("<ul style='list-style-type: none; padding-left: 0;'>");
            html.append("<li><b>ID:</b> ").append(r2.getIdReceta()).append("</li>");
            html.append("<li><b>Descripción:</b> <span style='color: #2E8B57;'>").append(r2.getDescripcion()).append("</span></li>");
            html.append("<li><b>Autor:</b> ").append(r2.getAutor().getNombre()).append("</li>");
            html.append("<li><b>Categoría:</b> <span style='color: #FF6347;'>").append(r2.getCategoria()).append("</span></li>");
            html.append("</ul></div>");
            
            // Análisis
            html.append("<div style='background-color: #FFF8DC; border: 2px solid #FF8C00; border-radius: 8px; padding: 10px;'>");
            html.append("<h3 style='color: #FF8C00; margin-top: 0;'>ANÁLISIS COMPARATIVO</h3>");
            
            int tiempo1 = r1.getTiempoPreparacion() + r1.getTiempoCoccion();
            int tiempo2 = r2.getTiempoPreparacion() + r2.getTiempoCoccion();
            
            html.append("<h4 style='color: #8B4513;'> Tiempo Total:</h4>");
            html.append("<ul style='list-style-type: none; padding-left: 0;'>");
            html.append("<li><b>Receta 1:</b> <span style='color: #4169E1;'>").append(tiempo1).append(" minutos</span></li>");
            html.append("<li><b>Receta 2:</b> <span style='color: #32CD32;'>").append(tiempo2).append(" minutos</span></li>");
            
            if (tiempo1 < tiempo2) {
                html.append("<li><b>Ganador:</b> <span style='color: #DC143C; font-size: 14px;'>Receta 1 es más rápida</span></li>");
            } else if (tiempo2 < tiempo1) {
                html.append("<li><b>Ganador:</b> <span style='color: #DC143C; font-size: 14px;'>Receta 2 es más rápida</span></li>");
            } else {
                html.append("<li><b>Resultado:</b> <span style='color: #FF8C00;'>Mismo tiempo de preparación</span></li>");
            }
            html.append("</ul>");
            
            html.append("<h4 style='color: #8B4513;'>Calificaciones:</h4>");
            html.append("<ul style='list-style-type: none; padding-left: 0;'>");
            html.append("<li><b>Receta 1:</b> ").append(r1.getCalificacion()).append("/5.0</li>");
            html.append("<li><b>Receta 2:</b> ").append(r2.getCalificacion()).append("/5.0</li>");
            
            if (r1.getCalificacion() > r2.getCalificacion()) {
                html.append("<li><b>Ganador:</b> <span style='color: #DC143C; font-size: 14px;'>Receta 1 mejor calificada</span></li>");
            } else if (r2.getCalificacion() > r1.getCalificacion()) {
                html.append("<li><b>Ganador:</b> <span style='color: #DC143C; font-size: 14px;'>Receta 2 mejor calificada</span></li>");
            } else {
                html.append("<li><b>⚖️ Resultado:</b> <span style='color: #FF8C00;'>Misma calificación</span></li>");
            }
            html.append("</ul></div>");
            
            html.append("</body></html>");
            
            JOptionPane.showMessageDialog(null, html.toString(), 
                                        "Comparación de Recetas", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Los IDs deben ser numeros validos", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void crearRecetasEjemplo(OperacionCrud servicio) {
        try {
            Pais colombia = new Pais("CO", "Colombia");
            Pais mexico = new Pais("MX", "Mexico");
            
            Autor kevin = new Autor("Kevin Ovalle", colombia, "123456", 30, 10, "kevin@email.com");
            Autor ana = new Autor("Ana Garcia", mexico, "654321", 28, 5, "ana@email.com");
            
            Ingrediente[] ingredientes1 = {
                new Ingrediente("Harina", "g", 500.0),
                new Ingrediente("Azucar", "g", 200.0)
            };
            
            Instruction[] instrucciones1 = {
                new Instruction("INS01", 1, "Mezclar ingredientes", 5, "Facil")
            };
            
            valorNutricional valor1 = new valorNutricional(200, 10, 5, 25);
            comentario com1 = new comentario("C01", "Carlos", "2025-08-21", 4.5);
            
            Receta receta1 = new Receta(
                "Facil", ingredientes1, kevin, instrucciones1,
                20, 30, "Horno", "Postre", 6, "Colombiana",
                "Bizcocho tradicional", valor1, 1, colombia,
                2015, false, com1, 4.7
            );
            
            Ingrediente[] ingredientes2 = {
                new Ingrediente("Chocolate", "g", 100.0)
            };
            
            Instruction[] instrucciones2 = {
                new Instruction("INS02", 1, "Derretir chocolate", 10, "Media")
            };
            
            valorNutricional valor2 = new valorNutricional(300, 15, 4, 40);
            comentario com2 = new comentario("C02", "Luis", "2025-09-01", 5.0);
            
            RecetaPostre receta2 = new RecetaPostre(
                "Media", ingredientes2, ana, instrucciones2,
                15, 25, "Horno", "Postre", 4, "Vegana",
                "Brownie saludable", valor2,
                2, mexico, 2022, true, com2, 4.9, 8
            );
            
            servicio.create(receta1);
            servicio.create(receta2);
            
        } catch (Exception e) {
            System.out.println("Error creando ejemplos: " + e.getMessage());
        }
    }
    
    public static Receta capturarRecetaUsuario() {
        try {
            String idStr = JOptionPane.showInputDialog(null, "ID de la receta:", 
                                                     "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (idStr == null || idStr.trim().isEmpty()) return null;
            int id = Integer.parseInt(idStr.trim());
            
            String descripcion = JOptionPane.showInputDialog(null, "Descripcion de la receta:", 
                                                           "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (descripcion == null || descripcion.trim().isEmpty()) return null;
            
            String[] dificultades = {"Facil", "Media", "Alta"};
            int diffIndex = JOptionPane.showOptionDialog(null, "Seleccione la dificultad:", 
                                                       "Dificultad", JOptionPane.DEFAULT_OPTION, 
                                                       JOptionPane.QUESTION_MESSAGE, null, dificultades, dificultades[0]);
            if (diffIndex == -1) return null;
            String dificultad = dificultades[diffIndex];
            
            String tipoCoccion = JOptionPane.showInputDialog(null, "Tipo de coccion (ej: Horno, Estufa):", 
                                                           "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (tipoCoccion == null || tipoCoccion.trim().isEmpty()) return null;
            
            String tipoReceta = JOptionPane.showInputDialog(null, "Tipo de receta (ej: Postre, Entrada):", 
                                                          "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (tipoReceta == null || tipoReceta.trim().isEmpty()) return null;
            
            String categoria = JOptionPane.showInputDialog(null, "Categoria (ej: Colombiana, Vegana):", 
                                                         "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (categoria == null || categoria.trim().isEmpty()) return null;
            
            String tiempoPrepStr = JOptionPane.showInputDialog(null, "Tiempo de preparacion (minutos):", 
                                                             "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (tiempoPrepStr == null || tiempoPrepStr.trim().isEmpty()) return null;
            int tiempoPrep = Integer.parseInt(tiempoPrepStr.trim());
            
            String tiempoCocStr = JOptionPane.showInputDialog(null, "Tiempo de coccion (minutos):", 
                                                            "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (tiempoCocStr == null || tiempoCocStr.trim().isEmpty()) return null;
            int tiempoCoc = Integer.parseInt(tiempoCocStr.trim());
            
            String porcionesStr = JOptionPane.showInputDialog(null, "Numero de porciones:", 
                                                            "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (porcionesStr == null || porcionesStr.trim().isEmpty()) return null;
            int porciones = Integer.parseInt(porcionesStr.trim());
            
            String calificacionStr = JOptionPane.showInputDialog(null, "Calificacion (0.0 - 5.0):", 
                                                               "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (calificacionStr == null || calificacionStr.trim().isEmpty()) return null;
            double calificacion = Double.parseDouble(calificacionStr.trim());
            
            String anioStr = JOptionPane.showInputDialog(null, "Año de creacion:", 
                                                       "Datos de la Receta", JOptionPane.QUESTION_MESSAGE);
            if (anioStr == null || anioStr.trim().isEmpty()) return null;
            int anio = Integer.parseInt(anioStr.trim());
            
            int saludableInt = JOptionPane.showConfirmDialog(null, "¿Es una receta saludable?", 
                                                           "Receta Saludable", JOptionPane.YES_NO_OPTION);
            if (saludableInt == -1) return null;
            boolean saludable = (saludableInt == JOptionPane.YES_OPTION);
            JOptionPane.showMessageDialog(null, "Ahora ingrese los datos del autor", 
                                        "Datos del Autor", JOptionPane.INFORMATION_MESSAGE);
            
            String nombreAutor = JOptionPane.showInputDialog(null, "Nombre del autor:", 
                                                           "Datos del Autor", JOptionPane.QUESTION_MESSAGE);
            if (nombreAutor == null || nombreAutor.trim().isEmpty()) return null;
            
            String cedula = JOptionPane.showInputDialog(null, "Cedula del autor:", 
                                                      "Datos del Autor", JOptionPane.QUESTION_MESSAGE);
            if (cedula == null || cedula.trim().isEmpty()) return null;
            
            String edadStr = JOptionPane.showInputDialog(null, "Edad del autor:", 
                                                       "Datos del Autor", JOptionPane.QUESTION_MESSAGE);
            if (edadStr == null || edadStr.trim().isEmpty()) return null;
            int edad = Integer.parseInt(edadStr.trim());
            
            String experienciaStr = JOptionPane.showInputDialog(null, "Años de experiencia:", 
                                                              "Datos del Autor", JOptionPane.QUESTION_MESSAGE);
            if (experienciaStr == null || experienciaStr.trim().isEmpty()) return null;
            int experiencia = Integer.parseInt(experienciaStr.trim());
            
            String email = JOptionPane.showInputDialog(null, "Email del autor:", 
                                                     "Datos del Autor", JOptionPane.QUESTION_MESSAGE);
            if (email == null || email.trim().isEmpty()) return null;
            
            String pais = JOptionPane.showInputDialog(null, "Pais del autor:", 
                                                    "Datos del Autor", JOptionPane.QUESTION_MESSAGE);
            if (pais == null || pais.trim().isEmpty()) return null;
            
            // Ingrediente básico
            JOptionPane.showMessageDialog(null, "Ingrese un ingrediente principal", 
                                        "Ingrediente", JOptionPane.INFORMATION_MESSAGE);
            
            String nombreIng = JOptionPane.showInputDialog(null, "Nombre del ingrediente:", 
                                                         "Ingrediente", JOptionPane.QUESTION_MESSAGE);
            if (nombreIng == null || nombreIng.trim().isEmpty()) return null;
            
            String cantidadStr = JOptionPane.showInputDialog(null, "Cantidad:", 
                                                           "Ingrediente", JOptionPane.QUESTION_MESSAGE);
            if (cantidadStr == null || cantidadStr.trim().isEmpty()) return null;
            double cantidad = Double.parseDouble(cantidadStr.trim());
            
            String unidad = JOptionPane.showInputDialog(null, "Unidad (ej: g, ml, unidades):", 
                                                      "Ingrediente", JOptionPane.QUESTION_MESSAGE);
            if (unidad == null || unidad.trim().isEmpty()) return null;
            
            // Instrucción básica
            JOptionPane.showMessageDialog(null, "Ingrese una instruccion principal", 
                                        "Instruccion", JOptionPane.INFORMATION_MESSAGE);
            
            String descInst = JOptionPane.showInputDialog(null, "Descripcion de la instruccion:", 
                                                        "Instruccion", JOptionPane.QUESTION_MESSAGE);
            if (descInst == null || descInst.trim().isEmpty()) return null;
            
            String duracionStr = JOptionPane.showInputDialog(null, "Duracion en minutos:", 
                                                           "Instruccion", JOptionPane.QUESTION_MESSAGE);
            if (duracionStr == null || duracionStr.trim().isEmpty()) return null;
            int duracion = Integer.parseInt(duracionStr.trim());
            
            Pais paisObj = new Pais("CO", pais);
            Autor autor = new Autor(nombreAutor, paisObj, cedula, edad, experiencia, email);
            
            Ingrediente[] ingredientes = {new Ingrediente(nombreIng, unidad, cantidad)};
            Instruction[] instrucciones = {new Instruction("INS01", 1, descInst, duracion, dificultad)};
            
            valorNutricional valor = new valorNutricional(200, 10, 5, 30);
            comentario com = new comentario("C01", "Usuario", "2025-10-01", calificacion);
            
            return new Receta(
                dificultad, ingredientes, autor, instrucciones,
                tiempoPrep, tiempoCoc, tipoCoccion, tipoReceta,
                porciones, categoria, descripcion, valor, id, paisObj,
                anio, saludable, com, calificacion
            );
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese valores numericos validos", 
                                        "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return null;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al capturar datos: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    public static void mostrarDatosReceta(Receta receta) {
        if (receta == null) {
            JOptionPane.showMessageDialog(null, 
                "<html><body style='color: red; font-size: 12px;'><b>Error: Receta nula</b></body></html>", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family: Arial; width: 400px;'>");
        
        html.append("<h2 style='color: #2E8B57; text-align: center; margin-bottom: 15px;'>DETALLES DE LA RECETA</h2>");
        
        html.append("<div style='background-color: #F0F8FF; padding: 10px; border-radius: 8px; margin-bottom: 10px;'>");
        html.append("<h3 style='color: #4169E1; margin-top: 0;'>Información Básica</h3>");
        html.append("<ul style='list-style-type: none; padding-left: 0;'>");
        html.append("<li><b>ID:</b> ").append(receta.getIdReceta()).append("</li>");
        html.append("<li><b>Descripción:</b> ").append(receta.getDescripcion()).append("</li>");
        html.append("<li><b>Dificultad:</b> <span style='color: #FF6347;'>").append(receta.getDificultad()).append("</span></li>");
        html.append("<li><b>Cocción:</b> ").append(receta.getTipoCoccion()).append("</li>");
        html.append("<li><b>Tipo:</b> ").append(receta.getTipoReceta()).append("</li>");
        html.append("<li><b>Categoría:</b> <span style='color: #32CD32;'>").append(receta.getCategoria()).append("</span></li>");
        html.append("</ul></div>");
        
        html.append("<div style='background-color: #FFF8DC; padding: 10px; border-radius: 8px; margin-bottom: 10px;'>");
        html.append("<h3 style='color: #FF8C00; margin-top: 0;'>Tiempos y Porciones</h3>");
        html.append("<ul style='list-style-type: none; padding-left: 0;'>");
        html.append("<li><b>Preparación:</b> ").append(receta.getTiempoPreparacion()).append(" minutos</li>");
        html.append("<li><b>Cocción:</b> ").append(receta.getTiempoCoccion()).append(" minutos</li>");
        html.append("<li><b>Tiempo Total:</b> <span style='color: #DC143C;'>").append(receta.getTiempoPreparacion() + receta.getTiempoCoccion()).append(" minutos</span></li>");
        html.append("<li><b>👥 Porciones:</b> ").append(receta.getPorciones()).append(" personas</li>");
        html.append("</ul></div>");
        
        html.append("<div style='background-color: #F5F5DC; padding: 10px; border-radius: 8px; margin-bottom: 10px;'>");
        html.append("<h3 style='color: #8B4513; margin-top: 0;'>Calificación y Características</h3>");
        html.append("<ul style='list-style-type: none; padding-left: 0;'>");
        html.append("<li><b>Calificación:</b> ").append(receta.getCalificacion()).append("/5.0</li>");
        html.append("<li><b>Año:</b> ").append(receta.getAnioCreacion()).append("</li>");
        html.append("<li><b>Saludable:</b> ");
        if (receta.isEsSaludable()) {
            html.append("<span style='color: #228B22;'>Sí</span></li>");
        } else {
            html.append("<span style='color: #DC143C;'>No</span></li>");
        }
        html.append("</ul></div>");
        
        html.append("<div style='background-color: #E6E6FA; padding: 10px; border-radius: 8px; margin-bottom: 10px;'>");
        html.append("<h3 style='color: #9370DB; margin-top: 0;'>Autor</h3>");
        html.append("<ul style='list-style-type: none; padding-left: 0;'>");
        html.append("<li><b>Nombre:</b> ").append(receta.getAutor().getNombre()).append("</li>");
        html.append("<li><b>Email:</b> <span style='color: #4169E1;'>").append(receta.getAutor().getEmail()).append("</span></li>");
        html.append("<li><b>País:</b> ").append(receta.getAutor().getPais().toString()).append("</li>");
        html.append("</ul></div>");
        
        html.append("<div style='background-color: #F0FFF0; padding: 10px; border-radius: 8px; margin-bottom: 10px;'>");
        html.append("<h3 style='color: #228B22; margin-top: 0;'>Ingredientes</h3>");
        html.append("<ol style='padding-left: 20px;'>");
        for (int i = 0; i < receta.getIngredientes().length; i++) {
            Ingrediente ing = receta.getIngredientes()[i];
            html.append("<li><b>").append(ing.getNombre()).append(":</b> ")
                .append("<span style='color: #FF6347;'>").append(ing.getCantidad()).append(" ").append(ing.getUnidad()).append("</span></li>");
        }
        html.append("</ol></div>");
        
        html.append("<div style='background-color: #FFF0F5; padding: 10px; border-radius: 8px;'>");
        html.append("<h3 style='color: #C71585; margin-top: 0;'>Instrucciones</h3>");
        html.append("<ol style='padding-left: 20px;'>");
        for (int i = 0; i < receta.getInstrucciones().length; i++) {
            Instruction inst = receta.getInstrucciones()[i];
            html.append("<li><b>").append(inst.getDescripcion()).append("</b>")
                .append(" <span style='color: #FF8C00;'>(").append(inst.getDuracion()).append(" min)</span></li>");
        }
        html.append("</ol></div>");
        
        html.append("</body></html>");
        
        JOptionPane.showMessageDialog(null, html.toString(), 
                                    "Detalles de la Receta", JOptionPane.INFORMATION_MESSAGE);
    }
}
