package Models;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
@Schema(description = "Entidad que representa la inscripción de un usuario en un curso")
public class Registrations {

    @Schema(description = "Identificador único de la inscripción", example = "200")
    private long id;

    @Schema(description = "Identificador del usuario inscrito", example = "1")
    private long userId;

    @Schema(description = "Identificador del curso inscrito", example = "10")
    private long courseId;

    @Schema(description = "Progreso del usuario en el curso (0.0 - 100.0)", example = "75.5")
    private double progress;

    @Schema(description = "Fecha y hora de inscripción", example = "2025-09-10T10:15:30")
    private LocalDateTime registrationDate;

    @Schema(description = "Estado de la inscripción (inscrito, en_progreso, finalizado)", example = "en_progreso")
    private String state;

    public Registrations(){

    }

    public Registrations(long id, long userId, long courseId, double progress, LocalDateTime registrationDate, String state) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        this.progress = progress;
        this.registrationDate = registrationDate;
        this.state = state;
    }

    //Getters
    public long getId() {
        return id;
    }

    public long getUserId() {
        return userId;
    }

    public double getProgress() {
        return progress;
    }

    public long getCourseId() {
        return courseId;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public String getState() {
        return state;
    }

    //Setters
    public void setId(long id) {
        this.id = id;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setProgress(double progress) {
        this.progress = progress;
    }

    public void setState(String state) {
        this.state = state;
    }
}

