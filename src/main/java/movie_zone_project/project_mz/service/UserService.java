package movie_zone_project.project_mz.service;

import movie_zone_project.project_mz.model.UserModel;
import movie_zone_project.project_mz.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public boolean registerUser(UserModel user) {
        if (user.getNameUser().length() < 10) {
            return false;
        }

        if (userRepository.findByUserEmail(user.getUserEmail()).isPresent()) {
            return false; //Email existente
        }
        userRepository.save(user);
        return true;
    }

    @PostMapping("/login-usuario")
    public String login(@RequestParam String userEmail, @RequestParam String userPassword, Model model) {
        // 1. busca us email
        Optional<UserModel> userOpt = userRepository.findByUserEmail(userEmail);

        if (userOpt.isPresent()) {
            UserModel user = userOpt.get();
            // 2. senha - banco
            if (user.getUserPassword().equals(userPassword)) {
                return "redirect:/index"; // Login sucesso!
            }
        }

        // 3.erro
        model.addAttribute("erro", "E-mail ou senha incorretos.");
        return "login";
    }
}
