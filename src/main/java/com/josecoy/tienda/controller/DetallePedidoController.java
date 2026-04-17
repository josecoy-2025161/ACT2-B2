package com.josecoy.tienda.controller;
import com.josecoy.tienda.entity.Categoria;
import com.josecoy.tienda.entity.DetallePedido;
import com.josecoy.tienda.service.DetallePedidoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@Validated
@RequestMapping("/detalle-pedido")
public class DetallePedidoController {
    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("detalle", detallePedidoService.listar());
        return "detalle-pedido";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("detalle", new DetallePedido());
        model.addAttribute("modoEdicion", false);
        return "detalle-pedido-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("detalle") DetallePedido detallePedido, BindingResult result,
                        Model model){
        if (result.hasErrors()){
            model.addAttribute("modoEdicion", false);
            return "detalle-pedido-form";
        }
        detallePedidoService.crear(detallePedido);
        return "redirect:/detalle-pedido";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model){
        DetallePedido detallePedido= detallePedidoService.buscarPorId(id);
        model.addAttribute("detalle", detallePedido);
        model.addAttribute("modoEdicion", true);
        return "detalle-pedido-form";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Integer id,
                             @Valid @ModelAttribute("detalle") DetallePedido detallePedido,
                             BindingResult result,
                             Model model){

        if (result.hasErrors()){
            model.addAttribute("modoEdicion", true);
            return "detalle-pedido-form";
        }

        detallePedidoService.actualizar(id, detallePedido);
        return "redirect:/detalle-pedido";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id){
        detallePedidoService.eliminar(id);
        return "redirect:/detalle-pedido";
    }
}
