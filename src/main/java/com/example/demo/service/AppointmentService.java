package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Appointment;
import com.example.demo.repository.AppointmentRepository;

@Service
public class AppointmentService {
	@Autowired 
	private AppointmentRepository appointmentRepository;
	
	public Appointment createAppointment(Appointment appointment) {
		try {
			appointmentRepository.save(appointment);
			return appointment;
		} catch (Exception e) {
			return null;
		}
	}
}
