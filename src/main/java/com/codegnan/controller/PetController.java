package com.codegnan.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PetController {
	@RequestMapping(value = "/petanimals")
	public String getPetAnimals() {
		return "petlist";
	}
	
	@RequestMapping(value = "/cow")
	public String getCow() {
		return "cow";
	}

	@RequestMapping(value = "/dog")
	public String getDog() {
		return "dog";
	}

	@RequestMapping(value = "/cat")
	public String getCat() {
		return "cat";
	}
}
