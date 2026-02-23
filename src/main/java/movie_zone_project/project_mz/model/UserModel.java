package movie_zone_project.project_mz.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
@Data
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nameUser;

    @Email(message = "Email inválido")
    @Column(unique = true)
    private String userEmail;

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")
    private String userPassword;
}
