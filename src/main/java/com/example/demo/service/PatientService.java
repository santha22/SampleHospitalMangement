package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.models.Patient;
import com.example.demo.repository.PatientRepository;

@Service
public class PatientService {
	private static final Logger logger = LoggerFactory.getLogger(PatientService.class);
	@Autowired
	private PatientRepository patientRepository;
	
	public Page<Patient> getAllPatients(int page, int size) {
		try {
			System.out.println("Into service layer");
			Pageable pageable = PageRequest.of(page, size);
			return patientRepository.findAll(pageable);
		} catch (Exception e) {
			System.out.println("Error message: " + e.getMessage());
			logger.error("An error occured while fetching all patients: {}", e.getMessage());
			return null;
		}
		
	}
	
	public Patient getPatientById(Long id) {
		try {
			Optional<Patient> patient = patientRepository.findById(id);
			return patient.orElse(null);
		} catch (Exception e) {
			System.out.println("Error message: " + e.getMessage());

			logger.error("An error occured while fetching patient with ID {} : {}", id, e.getMessage());
			return null;
		}
		
	}
	
	public Patient createPatient(Patient patient) {
		try {
			patientRepository.save(patient);
			return patient;
		} catch (Exception e) {
			// TODO: handle exception
			logger.error("An error occured while creating a patient: {}", e.getMessage(), e);
			return null;
		}
	}
	
	public void deletePatient(Long id) {
		try {
			logger.info("Deleting patient with id: {}", id);
			patientRepository.deleteById(id);
		} catch (Exception e) {
			logger.error("An error occured while deleting patient with ID {}: {}", id, e.getMessage(), e);
		}
	}
	
	public Patient updatePatient(Long id, Patient updatedPatient) {
		try {
			Optional<Patient> existingPatient = patientRepository.findById(id);
			if (existingPatient.isPresent()) {
				Patient p = existingPatient.get();
				p.setName(updatedPatient.getName());
				p.setAge(updatedPatient.getAge());
				p.setGender(updatedPatient.getGender());
				patientRepository.save(p);
				
				return updatedPatient;
			} else {
				logger.error("Patient with ID {} not found", id);
				return null;
			}
		} catch (Exception e) {
			logger.error("An error occured while updating patient with ID {}: {}", id, e.getMessage(), e);
			return null;
		}
	}
}
