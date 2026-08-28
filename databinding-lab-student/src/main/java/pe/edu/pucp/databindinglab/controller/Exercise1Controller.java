package pe.edu.pucp.databindinglab.controller;

import pe.edu.pucp.databindinglab.model.Equipo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class Exercise1Controller {

    @GetMapping("/exercise1")
    public String form() {
        return "exercise1";
    }

    @PostMapping("/exercise1/requestparam")
    public String requestParam(
            @RequestParam String nombre,
            @RequestParam String tipo,
            @RequestParam String codigo,
            @RequestParam String fecha,
            Model model) {

        model.addAttribute("modo", "@RequestParam");
        model.addAttribute("resultado",
                "nombre=" + nombre + ", apellido=" + tipo + ", dni=" + codigo+", fecha=" + fecha);
        return "result";
    }

   // @GetMapping("/exercise1/listaPersonas")
   // public String listaPersonas(Model model) {
   //     ArrayList<Equipo> listaPersonas = new ArrayList<>();
   //     listaPersonas
    //    return "exercise1";
}



