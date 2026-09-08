package edu.wccnet.sealfleming.springMVC.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import domain.Pet;
import domain.PetRegService;


@Controller
public class MainController {

//	@RequestMapping("/views/processForm")
//	public String processForm(HttpServletRequest request, Model model) {
//		String newPetName = request.getParameter("petName");
//		newPetName = new StringBuilder(newPetName).reverse().toString();
//		model.addAttribute("newPetName", newPetName);
//		return "confirmation";
//	}

//	@RequestMapping("/views/processFormV2")
//	public String processFormV2(@RequestParam("petName") String allCapPetName, 
//								@RequestParam("petName") String newPetName, 
//								Model model) {
//		
//		allCapPetName = allCapPetName.toUpperCase();
//		model.addAttribute("allCapPetName", allCapPetName);
//		
//		
//		newPetName = new StringBuilder(newPetName).reverse().toString();
//		model.addAttribute("newPetName", newPetName);
//		return "confirmation";
//	}
	
	private PetRegService regService = new PetRegService();
	
	
	@RequestMapping("/showForm")
	public String showForm(Model model) {
		Pet pet = new Pet();
		model.addAttribute("pet", pet);
		
		return "info-form";
	}

	@RequestMapping("/processForm")
	public String processForm(
			@ModelAttribute("pet") Pet pet) {
		System.out.println(pet.getName());
		
		return "confirmation";
	}
	
	@ModelAttribute
	public void populateFormWithData(Model model) {
		model.addAttribute("speciesList", regService.populateSpecies());
		
	}
		


}
