package Models;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "Entidad que representa un certificado emitido por la plataforma")
public class Certifications {

    @Schema(description = "Identificador único del certificado", example = "500")
    private long id;

    @Schema(description = "Identificador del usuario al que pertenece el certificado", example = "1")
    private long userId;

    @Schema(description = "Identificador del curso certificado", example = "10")
    private long courseId;

    @Schema(description = "Fecha de emisión del certificado", example = "2025-09-01")
    private LocalDate issueDate;

    @Schema(description = "Hash único para validar autenticidad del certificado", example = "a1b2c3d4e5f6")
    private String hash;


    public Certifications (){

    }
    public Certifications (long id, long userId, long courseId, LocalDate issueDate, String hash) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        this.issueDate = issueDate;
        this.hash = hash;

    }

    //Getters

    public long getId() {
        return id;
    }

    public long getUserId() {
        return userId;
    }

    public long getCourseId() {
        return courseId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public String getHash() {
        return hash;
    }

    //Setters

    public void setId(long id) {
        this.id = id;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }
}
