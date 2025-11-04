package com.restaurante.controller;

import com.restaurante.service.CategoriaService;
import com.restaurante.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IndexController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public IndexController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }
    @GetMapping({"/","/inicio"})
    public String listado(Model model) {
        var productos = productoService.getProductos(true);
        model.addAttribute("productos", productos);

        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "/index";
    }
    @GetMapping("/consultas/{idCategoria}")
    public String listadoPorCategoria(@PathVariable("idCategoria") Integer idCategoria, Model model) {
        var categoriaOpt = categoriaService.getCategoria(idCategoria);
        if (categoriaOpt.isEmpty()) {
            model.addAttribute("productos", java.util.Collections.emptyList());
        } else {
            var productos = productoService.getProductosPorCategoria(idCategoria);
            model.addAttribute("productos", productos);
        }
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "/index";
    }

    @GetMapping("/menu")
    public String menu(Model model, @RequestParam(required = false) Integer idCategoria) {
        model.addAttribute("categorias", categoriaService.getCategorias(true));
        model.addAttribute("productos",
                idCategoria == null ? productoService.getProductos(true)
                                    : productoService.getProductosPorCategoria(idCategoria));
        return "templates.menu/listado";
    }
}
