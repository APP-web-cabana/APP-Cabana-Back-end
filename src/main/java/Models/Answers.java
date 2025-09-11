package Models;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Entidad que representa la respuesta de un usuario a una evaluación")
public class Answers {
    @Schema(description = "Identificador único de la respuesta", example = "400")
    private long id;

    @Schema(description = "Identificador de la evaluación respondida", example = "300")
    private long evaluationId;

    @Schema(description = "Identificador del usuario que responde", example = "1")
    private long userId;

    @Schema(description = "Puntuación obtenida en la evaluación", example = "85.0")
    private double score;

    @Schema(description = "Fecha y hora en que se registró la respuesta", example = "2025-09-10T11:20:00")
    private LocalDateTime date;

    public Answers() {

    }

    public Answers (long id, long evaluationId, long userId, double score, LocalDateTime date) {
        this.id = id;
        this.evaluationId = evaluationId;
        this.userId = userId;
        this.score = score;
        this.date = date;
    }

    //Getters
    public long getId() {
        return id;
    }

    public long getEvaluationId() {
        return evaluationId;
    }

    public long getUserId() {
        return userId;
    }

    public double getScore() {
        return score;
    }

    public LocalDateTime getDate() {
        return date;
    }

    //Setters

    public void setId(long id) {
        this.id = id;
    }

    public void setEvaluationId(long evaluationId) {
        this.evaluationId = evaluationId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
