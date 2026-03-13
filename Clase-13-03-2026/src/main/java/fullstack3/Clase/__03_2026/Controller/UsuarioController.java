package fullstack3.Clase.__03_2026.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fullstack3.Clase.__03_2026.Model.Usuario;
import fullstack3.Clase.__03_2026.Service.UsuarioService;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    @Autowired UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> usuarioListar(){
        return this.usuarioService.usuarioListar();

    }
    

}
