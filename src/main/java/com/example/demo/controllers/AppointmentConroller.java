package com.example.demo.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Appointment;
import com.example.demo.service.AppointmentService;
import com.example.demo.service.WebhookService;

@RestController
public class AppointmentConroller {
	@Autowired
	private AppointmentService appointmentService;
	
	@Autowired
	private WebhookService webhookService;
	
	@PostMapping
	public Appointment createAppointment(@RequestBody Appointment appointmentRequest) {
		System.out.println("Creating appointment");
		
		Appointment appointment = appointmentService.createAppointment(appointmentRequest);
		
		Map<String, Object> payload = new HashMap<String, Object>();
		payload.put("appointmentId", appointment.getId());
		payload.put("patientId", appointment.getPatientId());
		payload.put("doctorId", appointment.getDoctorId());
		payload.put("appointmentDate", appointment.getDate());
		
		String webhookUrl = "http://localhost:8080/webhook";
		webhookService.sendWebhook(webhookUrl, payload);
		
		return appointment; 
		
	}
}
