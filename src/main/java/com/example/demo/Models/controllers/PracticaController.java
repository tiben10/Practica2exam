package com.example.demo.Models.controllers;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.Models.Service.IMPracticaService;
//import com.example.demo.Models.dao.IMOperacionDAO;
import com.example.demo.Models.entity.MPractica;

@Controller
public class PracticaController {
	 @Autowired
	 //private IMOperacionDAO mOperacionDAO;
	 private IMPracticaService mPracticaService;
	 @RequestMapping(value="/listar",method=RequestMethod.GET)
	 public String Listar(Model model) {
		 model.addAttribute("Titulo", "Listado de personas");
		 model.addAttribute("MMarycielo",mPracticaService.findAll());
		 //MMarycieloDAO
		 return "listar";
	 }
	 @RequestMapping(value="/create")
	 public String crear(Map<String,Object>model) {
		 MPractica mMarycielo=new MPractica();
		 model.put("mMarycielo", mMarycielo);
		 model.put("Titulo", "Formulario de Personas");
		 return "create";
	 }
	 @RequestMapping(value="/create",method=RequestMethod.POST)
	 public String guardar(MPractica mmarycielo,Model model) {
		 mPracticaService.save(mmarycielo);
		 model.addAttribute("MMarycielo", mPracticaService.findAll());
		 return "redirect:/listar";
	 }

	 @RequestMapping(value="/edit/{id}")
	 public String Edit(@PathVariable(value="id")long id,Map<String, Object>model) {
		 MPractica mMarycielo=null;
		 if(id>0) {
			 mMarycielo=mPracticaService.findOne(id);
		 }else {
			 return "listar";
		 }
		 model.put("mMarycielo", mMarycielo);
		 model.put("Titulo", "Formulario de Personas");
		 return "edit";
	 }

	@PostMapping("/edit")
	public String guardarOperacion(@ModelAttribute("mMarycielo") MPractica mMarycielo, Model model) {
	       try {
	    	   //mMarycieloService.saveEdit(mMarycielo); 
	    	   mPracticaService.save(mMarycielo); 
	    	   model.addAttribute("MMarycielo", mPracticaService.findAll());
	           return "rediret:/listar"; 
	       } catch (Exception e) {
	           model.addAttribute("error", "Error al guardar: " + e.getMessage());

	           model.addAttribute("MMarycielo", mPracticaService.findAll());
	           return "listar"; 
	       }
	   }
	@RequestMapping(value="/delete/{id}")
	public String delete(@PathVariable(value="id")long id,Map<String,Object>model) {
		MPractica mMarycielo=null;
		if(id>0)
		{
			mMarycielo=mPracticaService.findOne(id);
		}else {
			return "listar";
		}
		model.put("mMarycielo", mMarycielo);
		model.put("Titulo", "Formulario de eliminar Personas");
		return "delete";
	}
	@PostMapping("/delete")
	public String eliminarOperacion(@RequestParam("mId")Long id,Model model)
	{
		try {
			mPracticaService.delete(id);//Eliminamos el registro
			model.addAttribute("MMarycielo",mPracticaService.findAll());
			return "listar";
		}
		catch(Exception e){
			model.addAttribute("error", "Error al eliminar:"+e.getMessage());
			model.addAttribute("MMarycielo",mPracticaService.findAll());
			return "listar";
		}
		}
	 @RequestMapping(value="/details/{id}")
	 public String Details(@PathVariable(value="id")long id,Map<String,Object>model)
	 {
		 MPractica mMarycielo=null;
		 if(id>0) {
			 mMarycielo=mPracticaService.findOne(id);
		 }else {
			 return "listar";
		 }
		 model.put("mMarycielo", mMarycielo);
		 return "details";
	 }
	}
