package dev.java10x.CadastroDeNinjas.Ninjacontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping

public class BoasVindasController {
    @GetMapping("/boasVindas")
    public String BomDia() {
        return "Bom dia";
    }

}
