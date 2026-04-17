package com.josecoy.tienda.controller;

import com.josecoy.tienda.entity.Usuario;
import com.josecoy.tienda.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@Validated
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("usuario", usuarioService.listar());
        return "usuario";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("modoEdicion", false);
        return "usuario-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("usuario") Usuario usuario, BindingResult result,
                        Model model){
        if (result.hasErrors()){
            model.addAttribute("modoEdicion", false);
            return "usuario-form";
        }
        usuarioService.crear(usuario);
        return "redirect:/usuario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model){
        Usuario usuario = usuarioService.buscarPorId(id);
        model.addAttribute("usuario", usuario);
        model.addAttribute("modoEdicion", true);
        return "usuario-form";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Integer id,
                             @Valid @ModelAttribute("usuario") Usuario usuario,
                             BindingResult result,
                             Model model){

        if (result.hasErrors()){
            model.addAttribute("modoEdicion", true);
            return "usuario-form";
        }

        usuarioService.actualizar(id, usuario);
        return "redirect:/usuario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id){
        usuarioService.eliminar(id);
        return "redirect:/usuario";
    }

    @GetMapping("/register")
    public String mostrarRegister(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "register";
    }

    @PostMapping("/register")
    public String registrar(@ModelAttribute Usuario usuario) {
        usuarioService.crear(usuario);
        return "redirect:/login";
    }

}
