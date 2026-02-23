package movie_zone_project.project_mz.repository;


import movie_zone_project.project_mz.model.MovieModel;
import movie_zone_project.project_mz.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<MovieModel, Long> {

    List<MovieModel> findByUser(UserModel user);
}
