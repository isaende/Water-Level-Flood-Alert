package br.fiap.isabella564803.controller;

import br.fiap.isabella564803.web.dto.TrechoDTO;
import br.fiap.isabella564803.service.BairroService;
import br.fiap.isabella564803.service.TrechoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/trechos")
public class TrechoController {

    private static final List<String> TIPOS_CALCADA = List.of("Regular", "Irregular", "Escadaria", "Sem iluminação");
    private final TrechoService service;
    private final BairroService bairroService;

    public TrechoController(TrechoService service, BairroService bairroService) {
        this.service = service;
        this.bairroService = bairroService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("trechos", service.listar());

        return "trechos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("trecho", new TrechoDTO());
        model.addAttribute("bairros", bairroService.listar());
        model.addAttribute("tiposCalcada", TIPOS_CALCADA);

        return "trechos/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("trecho", service.buscarPorId(id));
        model.addAttribute("bairros", bairroService.listar());
        model.addAttribute("tiposCalcada", TIPOS_CALCADA);

        return "trechos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("trecho") TrechoDTO dto, BindingResult result, Model model, RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("bairros", bairroService.listar());
            model.addAttribute("tiposCalcada", TIPOS_CALCADA);
            return "trechos/form";
        }
        service.salvar(dto);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Trecho salvo com sucesso.");

        return "redirect:/trechos";
    }

    @PostMapping("/{id}/excluir")

    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        try {
            service.excluir(id);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Trecho excluído com sucesso.");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }

        return "redirect:/trechos";
    }

}