package Models;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidad que representa un curso dentro de la plataforma")
public class Courses {

    @Schema(description = "Identificador único del curso", example = "10")
    private long id;

    @Schema(description = "Título del curso", example = "Introducción a Java")
    private String heading;

    @Schema(description = "Descripción del curso", example = "Curso básico de programación en Java")
    private String description;

    @Schema(description = "Duración estimada en horas", example = "40")
    private int stimatedDuration;

    @Schema(description = "Nivel de dificultad del curso", example = "Básico")
    private int level;

    public Courses (){

    }

    //constructor
    public Courses (long id, String heading, String description, int stimatedDuration, int level) {
        this.id = id;
        this.heading = heading;
        this.description = description;
        this.stimatedDuration = stimatedDuration;
        this.level = level;

    }


    //Getters
    public long getId() {
        return id;
    }

    public String getHeading() {
        return heading;
    }

    public String getDescription() {
        return description;
    }

    public int getStimatedDuration() {
        return stimatedDuration;
    }

    public int getLevel() {
        return level;
    }

    //Setters
    public void setId(long id) {
        this.id = id;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStimatedDuration(int stimatedDuration) {
        this.stimatedDuration = stimatedDuration;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}
