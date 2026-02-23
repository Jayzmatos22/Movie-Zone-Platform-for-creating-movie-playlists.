package movie_zone_project.project_mz.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
@Data
public class MovieModel {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserModel user;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "O nome do filme é obrigatório")
    private String nameMovie;

    @Min(0)
    @Max(10)
    @NotNull(message = "A nota é obrigatória!")
    private Double rateMovie;

    @NotNull(message = "A data é obrigatória!")
    @PastOrPresent(message = "A data não pode ser futura!")
    private LocalDate dateViewMovie;


    public Double getRateMovie() {
        return rateMovie;
    }

    public void setRateMovie(Double rateMovie) {
        this.rateMovie = rateMovie;
    }

    public String getNameMovie() {
        return nameMovie;
    }

    public void setNameMovie(String nameMovie) {
        this.nameMovie = nameMovie;
    }

    public LocalDate getDateViewMovie() {
        return dateViewMovie;
    }

    public void setDateViewMovie(LocalDate dateViewMovie) {
        this.dateViewMovie = dateViewMovie;
    }


}
