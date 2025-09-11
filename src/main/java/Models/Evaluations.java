package Models;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidad que representa una evaluación dentro de un curso o módulo")
public class Evaluations {

    @Schema(description = "Identificador único de la evaluación", example = "300")
    private long id;

    @Schema(description = "Identificador del módulo asociado", example = "100")
    private long moduleId;

@Schema(description = "Título de la evaluación", example = "Quiz de variables")
   private String heading;

    @Schema(description = "Tipo de evaluación (MCQ, ABIERTO, PRACTICA)", example = "MCQ")
    private String type;

    @Schema(description = "Puntaje máximo de la evaluación", example = "100")
    private double scoreMax;

    public Evaluations(){

    }

    public Evaluations(long id, long moduleId, String heading, String type, double scoreMax) {
        this.id = id;
        this.moduleId = moduleId;
        this.heading = heading;
        this.type = type;
        this.scoreMax = scoreMax;
    }

    //Getters

    public long getId() {
        return id;
    }

    public long getModuleId() {
        return moduleId;
    }

    public String getType() {
        return type;
    }

    public double getScoreMax() {
        return scoreMax;
    }

    public String getHeading() {
        return heading;
    }

    //Setters
    public void setId(long id) {
        this.id = id;
    }
    public void setModuleId(long moduleId) {
        this.moduleId = moduleId;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setScoreMax(double scoreMax) {
        this.scoreMax = scoreMax;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }
}

