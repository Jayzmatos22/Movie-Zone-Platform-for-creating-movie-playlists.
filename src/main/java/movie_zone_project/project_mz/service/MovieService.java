package movie_zone_project.project_mz.service;

import movie_zone_project.project_mz.model.MovieModel;
import movie_zone_project.project_mz.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.crypto.Data;
import java.time.LocalDate;
import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    // Método para listar todos os filmes
    public List<MovieModel> listAll() {
        return movieRepository.findAll();
    }

    // Adicionar / salvar.
    public boolean addMovie(MovieModel movie) {
        if (movie.getRateMovie() < 0 || movie.getRateMovie() > 10) {
            return false;
        }

        if (movie.getDateViewMovie() == null || movie.getDateViewMovie().isAfter(LocalDate.now())) {
            return false;
        }

        movieRepository.save(movie);
        return true;
    }
}
