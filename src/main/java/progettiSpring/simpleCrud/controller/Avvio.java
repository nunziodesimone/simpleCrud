package progettiSpring.simpleCrud.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import progettiSpring.simpleCrud.model.Utente;
import progettiSpring.simpleCrud.repository.IRepoUtente;
//@Controller: Gestiamo richieste in un'architettura 3-tiers (Monolite)
//@RestController: Gestiamo richieste in un'architettura N-tiers (MonoServizi)
@RestController
public class Avvio {
	@Autowired
	IRepoUtente iru;
	
	@GetMapping("/saluto")
	public String saluto() {
		return "Ciao house";
	}

	@GetMapping("/saluto2")
	public String saluto(@RequestParam String parte1, String parte2) {
		return parte1+" "+parte2;
		
	}
	
	@GetMapping("/upsert")
	public String upsert(Utente utente) {
		iru.save(utente);
		return "inserimento avvenuto con successo";
		
	}
	
	@GetMapping("/readAll")
	public List<Utente> readAll() {
		return iru.findAll();
		
	}

	@GetMapping("/readOne")
	public Utente readOne(@RequestParam int id) {
		return iru.findById(id);
	}

	@GetMapping("/remove")
	public String remove(@RequestParam int id) {
		iru.deleteById(id);
		return "Rimozione avvenuta con successo";
		
	}
	
}
