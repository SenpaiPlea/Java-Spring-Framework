package edu.wccnet.sealfleming.springMVC.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

	@RequestMapping("/showForm")
	public String showForm() {

		return "info-form";
	}

	@RequestMapping("/views/processForm")
	public String processForm(HttpServletRequest request, Model model) {
		String newPetName = request.getParameter("petName");
		newPetName = new StringBuilder(newPetName).reverse().toString();
		model.addAttribute("newPetName", newPetName);
		return "confirmation";
	}

	@RequestMapping("/views/processFormV2")
	public String processFormV2(@RequestParam("petName") String allCapPetName, 
								@RequestParam("petName") String newPetName, 
								Model model) {
		
		allCapPetName = allCapPetName.toUpperCase();
		model.addAttribute("allCapPetName", allCapPetName);
		
		
		newPetName = new StringBuilder(newPetName).reverse().toString();
		model.addAttribute("newPetName", newPetName);
		return "confirmation";
	}

}
