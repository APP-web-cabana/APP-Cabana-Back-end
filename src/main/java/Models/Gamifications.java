package Models;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidad que representa una insignia obtenida por gamificación")
public class Gamifications {

    @Schema(description = "Identificador único de la insignia", example = "600")
    private long id;

    @Schema(description = "Nombre de la insignia", example = "Finalizador de curso")
    private String name;

    @Schema(description = "Criterio para obtener la insignia", example = "Completar un curso al 100%")
    private String criterion;

    @Schema(description = "Ruta o nombre del icono de la insignia", example = "icono_curso.png")
    private String icon;


    public Gamifications(){

    }

    public Gamifications(long id, String name, String criterion, String icon) {
        this.id = id;
        this.name    = name;
        this.criterion = criterion;
        this.icon = icon;

    }

    //Getters
    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCriterion() {
        return criterion;
    }

    public String getIcon() {
        return icon;
    }

    //Setters
    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCriterion(String criterion) {
        this.criterion = criterion;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
