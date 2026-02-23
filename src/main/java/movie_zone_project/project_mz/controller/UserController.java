package movie_zone_project.project_mz.controller;

import jakarta.validation.Valid;
import movie_zone_project.project_mz.model.UserModel;
import movie_zone_project.project_mz.repository.UserRepository;
import movie_zone_project.project_mz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
public class UserController {

    @Autowired // O Spring "instancia" o repository aqui para você
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    public String aceptRegister(UserModel user){
        boolean sucess = userService.registerUser(user);

        if (sucess){
            return "redirect:/";
        } else {
            return "redirect:/?erro=dados-invalidos";
        }
    }

    @PostMapping("/login-usuario")
    public String logar(@RequestParam String userEmail, @RequestParam String userPassword, Model model, HttpSession session) {

        String emailLimpo = userEmail.trim().toLowerCase();
        String senhaLimpa = userPassword.trim();

        Optional<UserModel> userInBank = userRepository.findByUserEmail(emailLimpo);

        if (userInBank.isPresent()) {
            UserModel user = userInBank.get();

            if (user.getUserPassword().trim().equals(senhaLimpa)) {

                // Salva o user.
                session.setAttribute("usuarioLogado", user);

                System.out.println("Login bem-sucedido para: " + emailLimpo);
                return "redirect:/index";
            }
        }

        model.addAttribute("erro", "E-mail ou senha inválidos!");
        return "login";
    }

    @PostMapping("/cadastrar-usuario")
    public String cadastrar(@Valid UserModel user, BindingResult result, RedirectAttributes attributes) {

        // Erro, campo vazio.
        if (result.hasErrors()) {
            String msg = result.getFieldError().getDefaultMessage();
            attributes.addFlashAttribute("erro", msg);
            return "redirect:/register"; // Redireciona com o balão de erro
        }

        String emailForRegister = user.getUserEmail().trim().toLowerCase();
        Optional<UserModel> existUser = userRepository.findByUserEmail(emailForRegister);

        if (existUser.isPresent()) {
            attributes.addFlashAttribute("erro", "Este e-mail já está cadastrado!");
            return "redirect:/register";
        }

        try {
            user.setUserEmail(emailForRegister);
            userRepository.save(user);
            attributes.addFlashAttribute("sucesso", "Usuário cadastrado com sucesso!");
            return "redirect:/login";
        } catch (Exception e) {
            attributes.addFlashAttribute("erro", "Erro ao salvar no banco de dados.");
            return "redirect:/register";
        }
    }
}
