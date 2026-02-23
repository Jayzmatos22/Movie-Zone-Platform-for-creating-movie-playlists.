package movie_zone_project.project_mz.controller;


import movie_zone_project.project_mz.model.UserModel;
import movie_zone_project.project_mz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class NavigationController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") UserModel user, Model model) {
        boolean success = userService.registerUser(user);

        if (success) {
            // red home
            return "redirect:/login";
        } else {
            // red erro
            model.addAttribute("error", "Dados inválidos ou e-mail já cadastrado.");
            return "register";
        }
    }




    @GetMapping("/movies")
    public String movies() {
        return "movies";
    }

    @GetMapping("/register") // Objeto
    public String showRegisterPage(Model model) {
        model.addAttribute("userModel", new UserModel());
        return "register";
    }

    @GetMapping("/cadastrar")
    public String irParaPaginaRegistro(Model model) {
        // objeto vazio.
        model.addAttribute("userModel", new UserModel());
        return "register";
    }
}
