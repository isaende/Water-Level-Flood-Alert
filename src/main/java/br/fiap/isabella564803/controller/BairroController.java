package br.fiap.isabella564803.controller;

import br.fiap.isabella564803.service.BairroService;
import br.fiap.isabella564803.service.PainelService;
import br.fiap.isabella564803.web.dto.BairroDTO;
import br.fiap.isabella564803.web.dto.PainelItemDTO;
import org.springframework.ui.Model;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/bairros")
public class BairroController {

    private final BairroService service;
    private final PainelService painelService;

    public BairroController(BairroService service, PainelService painelService) {
        this.service = service;
        this.painelService = painelService;
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("bairroDTO") BairroDTO dto, BindingResult result, Model model, RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("zonas", List.of("Centro", "Norte", "Sul", "Leste", "Oeste"));
            return "bairros/form";
        }

        service.salvar(dto);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Bairro salvo com sucesso.");

        return "redirect:/bairros";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("bairroDTO", new BairroDTO());
        model.addAttribute("zonas", List.of("Centro", "Norte", "Sul", "Leste", "Oeste"));

        return "bairros/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("bairroDTO", service.buscarPorId(id));
        model.addAttribute("zonas", List.of("Centro", "Norte", "Sul", "Leste", "Oeste"));

        return "bairros/form";
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("bairros", service.listar());

        return "bairros/lista";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, Model model) {

        try {
            service.excluir(id);
            return "redirect:/bairros";
        } catch (RuntimeException e) {
            model.addAttribute("mensagemErro", e.getMessage());
            model.addAttribute("bairros", service.listar());
            return "bairros/lista";
        }
    }

    @GetMapping("/{id}/painel")
    public String painel(@PathVariable Long id, Model model) {

        List<PainelItemDTO> itens = painelService.montarPainel(id);
        long qtdNormal = itens.stream().filter(i -> "NORMAL".equals(i.getUltimoStatus())).count();
        long qtdAtencao = itens.stream().filter(i -> "ATENCAO".equals(i.getUltimoStatus())).count();
        long qtdAlerta = itens.stream().filter(i -> "ALERTA".equals(i.getUltimoStatus())).count();

        model.addAttribute("bairro", service.buscarPorId(id));
        model.addAttribute("painel", itens);
        model.addAttribute("qtdNormal", qtdNormal);
        model.addAttribute("qtdAtencao", qtdAtencao);
        model.addAttribute("qtdAlerta", qtdAlerta);

        return "bairros/painel";
    }
}


