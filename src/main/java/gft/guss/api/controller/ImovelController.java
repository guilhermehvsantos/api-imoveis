package gft.guss.api.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/imoveis")
public class ImovelController {

    @GetMapping
    public String listarImoveis() {
        return "Lista de imóveis";
    }

    @PostMapping
    public String salvarImoveis() {
        return "Imóvel salvo com sucesso";
    }

    @DeleteMapping("/{id}")
    public String deletarImoveis() {
        return "Imóvel deletado com sucesso";
    }

    @PutMapping("/{id}")
    public String atualizarImoveis() {
        return "Imóvel atualizado com sucesso";
    }
}
