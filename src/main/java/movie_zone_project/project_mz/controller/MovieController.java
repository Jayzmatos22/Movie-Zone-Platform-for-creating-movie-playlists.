package movie_zone_project.project_mz.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import movie_zone_project.project_mz.model.MovieModel;
import movie_zone_project.project_mz.model.UserModel;
import movie_zone_project.project_mz.repository.MovieRepository;
import movie_zone_project.project_mz.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/salvar-filme")
    public String save(MovieModel movie) {
        boolean sucess = movieService.addMovie(movie);

        if (sucess) {
            return "redirect:/movies";
        } else {
            return "redirect:/?erro=dados-invalidos";
        }
    }

    @Autowired
    private MovieRepository movieRepository;

    @GetMapping("/index")
    public String home(Model model) {
        // Objet0 => formulário e a lista de filmes já salvos
        model.addAttribute("movieModel", new MovieModel());
        model.addAttribute("movies", movieRepository.findAll());
        return "index";
    }

    @PostMapping("/add-movie")
    public String saveTheMovie(@Valid MovieModel movie, BindingResult result, RedirectAttributes attributes, HttpSession session) {

        UserModel usuarioLogado = (UserModel) session.getAttribute("usuarioLogado");

        if (usuarioLogado == null) {
            attributes.addFlashAttribute("erro", "Sessão expirada. Faça login novamente.");
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            attributes.addFlashAttribute("erro", "Preencha todos os campos corretamente!");
            return "redirect:/index";
        }

        // Vincula o filme ao usuário logado
        movie.setUser(usuarioLogado);
        movieRepository.save(movie);

        attributes.addFlashAttribute("sucesso", "Filme salvo na sua lista!");
        return "redirect:/index";
    }

    @GetMapping("/list-movies")
    public String listTheMovies(Model model, HttpSession session) {

        // Usuário logado
        UserModel usuarioLogado = (UserModel) session.getAttribute("usuarioLogado");

        // Acesso direto sem login
        if (usuarioLogado == null) {
            return "redirect:/login";
        }

        // findByUser
        List<MovieModel> list = movieRepository.findByUser(usuarioLogado);

        model.addAttribute("movies", list);
        return "movies";
    }
}
