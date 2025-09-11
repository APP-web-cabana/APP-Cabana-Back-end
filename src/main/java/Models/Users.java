package Models;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidad que representa a un usuario dentro de la plataforma")
public class Users {

    @Schema(description = "Identificador único del usuario", example = "1")
    private long id;

    @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
    private String name;

    @Schema(description = "Rol del usuario en el sistema (ADMIN, INSTRUCTOR, USER)", example = "USER")
    private String rol; // el rol se divide en usuario (el que consume los cursos) admin (administra los cursos y usuarios) y el instructor( imparte los cursos)

    @Schema(description = "Departamento al que pertenece el usuario", example = "Recursos Humanos")
    private String departament;

    @Schema(description = "Correo electrónico del usuario", example = "juan.perez@empresa.com")
    private String email;


    // constructor vacio
    public Users (){

    }

    //Constructor
    public Users (long id, String name, String rol, String departament, String email) {
        this.id = id;
        this.name = name;
        this.rol = rol;
        this.departament = departament;
        this.email = email;

    }

    //Getters
    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRol() {
        return rol;
    }

    public String getDepartament() {
        return departament;
    }

    public String getEmail() {
        return email;
    }

    //Setters
    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setDepartament(String departament) {
        this.departament = departament;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
