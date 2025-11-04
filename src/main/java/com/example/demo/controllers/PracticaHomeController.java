package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.demo.Models.Persona;
@Controller
//@RequestMapping("/app")
public class PracticaHomeController {
	@GetMapping({"/index",""})
	public String index(Model model) {
		model.addAttribute("contenido","Bienvenidos al Modulo de Personas");
		return "/index";
	}
	
	@RequestMapping("/yo")
	public String PrimeroYo(Model model) {
		Persona operacion=new Persona();
		operacion.setId(1);
		operacion.setNombre("Stiben");
		operacion.setApellido("Concepcion");
		operacion.setDni("61599886");
		operacion.setDireccion("Huacho");
		model.addAttribute("yo",operacion);
		
		return "yo";
	}
	
	@GetMapping({"/lClientes"})
	public String lClientes(Model model) {
		List<Persona> pers=new ArrayList<>();
		pers.add(new Persona(1,"Matias","De Paz","755796","Huarmey"));
		pers.add(new Persona(2,"Fabian","Mercado","755798","Huacho"));
		model.addAttribute("lClientes",pers);
		return "lClientes";
	}
}
