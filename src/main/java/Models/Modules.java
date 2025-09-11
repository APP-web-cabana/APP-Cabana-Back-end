package Models;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidad que representa un módulo dentro de un curso")
public class Modules {

    @Schema(description = "Identificador único del módulo", example = "100")
    private long id;

    @Schema(description = "Identificador del curso al que pertenece el módulo", example = "10")
    private long courseId;

    @Schema(description = "Título del módulo", example = "Variables y Tipos de Datos")
    private String heading;

    @Schema(description = "Tipo de contenido del módulo (video, texto, quiz, práctica)", example = "video")
    private String type;

    @Schema(description = "Orden en que aparece el módulo dentro del curso", example = "1")
    private String order;

    public Modules (){

    }

    public Modules (long id, long courseId, String heading, String type, String order) {
        this.id = id;
        this.courseId = courseId;
        this.heading = heading;
        this.type = type;
        this.order = order;

    }

    //Getters
    public long getId() {
        return id;
    }

    public long getCourseId() {
        return courseId;
    }

    public String getHeading() {
        return heading;
    }

    public String getType() {
        return type;
    }

    public String getOrder() {
        return order;
    }


    //Setters
    public void setId(long id) {
        this.id = id;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setOrder(String order) {
        this.order = order;
    }
}
