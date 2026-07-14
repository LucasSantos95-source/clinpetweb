package clinpetweb.controller;


import clinpetweb.model.Consulta;
import clinpetweb.repository.ConsultaRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class PaginaController {


    @Autowired
    private ConsultaRepository consultaRepository;



    @GetMapping("/")
    public String inicio() {

        return "index";

    }



    @GetMapping("/consulta")
    public String consulta(Model model) {

        model.addAttribute("consulta", new Consulta());

        return "consulta";

    }



    @PostMapping("/salvarConsulta")
    public String salvarConsulta(@ModelAttribute Consulta consulta) {


        consultaRepository.save(consulta);


        return "redirect:/listarConsultas";

    }



    @GetMapping("/listarConsultas")
    public String listarConsultas(Model model) {


        List<Consulta> consultas = consultaRepository.findAll();


        model.addAttribute("consultas", consultas);


        return "listaConsultas";

    }



    @GetMapping("/editarConsulta/{id}")
    public String editarConsulta(@PathVariable Long id, Model model) {


        Consulta consulta = consultaRepository.findById(id)
                .orElse(null);


        model.addAttribute("consulta", consulta);


        return "consulta";

    }



    @GetMapping("/excluirConsulta/{id}")
    public String excluirConsulta(@PathVariable Long id) {


        consultaRepository.deleteById(id);


        return "redirect:/listarConsultas";

    }



    @GetMapping("/analises")
    public String analises() {

        return "analises";

    }

}