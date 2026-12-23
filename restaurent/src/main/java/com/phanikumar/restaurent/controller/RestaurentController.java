package com.phanikumar.restaurent.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.phanikumar.restaurent.model.Restaurent;
import com.phanikumar.restaurent.repo.RestaurentRepo;

@RestController
@RequestMapping("/restaurent")
public class RestaurentController {

	@Autowired
	RestaurentRepo restaurentRepo;
	
	@GetMapping("/getAllRes")
	List<Restaurent>getAllRestaurents(){
		return restaurentRepo.findAll();
	}
	
	@PostMapping("/create")
	Restaurent createRestaurent(@RequestBody Restaurent restaurent) {
		return restaurentRepo.save(restaurent);
	}
	
	@GetMapping("/getRes/{id}")
	Restaurent getRestaurent(@PathVariable Integer id){
		return restaurentRepo.findById(id).get();
	}
	
	@DeleteMapping("/DelRes/{id}")
	String deleteRestaurent(@PathVariable Integer id){
		restaurentRepo.deleteById(id);
		return "Restaurent Deleted";
	}
	
	@PutMapping("/update/{id}")
	Restaurent updateRestaurent(@RequestBody Restaurent restaurent,@PathVariable Integer id) {
		Restaurent restaurentFromDB=restaurentRepo.findById(id).get();
		restaurentFromDB.setName(restaurent.getName());
		return restaurentRepo.save(restaurentFromDB);
	}
	
}
