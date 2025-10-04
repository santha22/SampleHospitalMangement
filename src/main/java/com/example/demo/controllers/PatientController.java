package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Patient;
import com.example.demo.service.PatientService;

@RestController
@RequestMapping("api/v1/patients")
public class PatientController {
	 @Autowired
	 private PatientService patientService;
	
	 @GetMapping
	 public Page<Patient> getAllPatients(@RequestParam(name="page", defaultValue =   "0") int page, 
			 @RequestParam(name="size", defaultValue = "2") int size) {
		 System.out.println("Fetching the patients");
		 return patientService.getAllPatients(page, size);
	 }
	 
	 @PostMapping
	 public Patient createPatient(@RequestBody Patient patient) {
		 System.out.println("Creating patient");
		 return patientService.createPatient(patient);
	 }
	 
	 @GetMapping("/{id}")
	 public Patient getPatientById(@PathVariable Long id) {
		 System.out.println("Fetching id by ID");
		 return null;
	 }
	 
	 @DeleteMapping("/{id}")
	 public void deletePatient(@PathVariable Long id) {
		 System.out.println("Deleted patient");
	 }
	 
	 @PutMapping("/{id}")
	 public void updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
		 System.out.println("Updated patient by ID");
	 }
}
